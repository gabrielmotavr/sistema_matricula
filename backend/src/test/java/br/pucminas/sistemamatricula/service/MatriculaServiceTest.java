package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.exception.RecursoNaoEncontradoException;
import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Curriculo;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Testa as regras do UC03 (matricular) e UC04 (cancelar) com repositórios simulados. */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class MatriculaServiceTest {

    private static final String SEMESTRE = "2027/1";

    @Mock private MatriculaRepository matriculaRepository;
    @Mock private AlunoRepository alunoRepository;
    @Mock private DisciplinaRepository disciplinaRepository;
    @Mock private CurriculoRepository curriculoRepository;
    @Mock private PeriodoMatriculaService periodoMatriculaService;
    @Mock private SistemaCobranca sistemaCobranca;

    @InjectMocks
    private MatriculaService service;

    private Disciplina disciplina;

    @BeforeEach
    void setUp() {
        Aluno aluno = new Aluno("Gabriel", "gabriel", "hash", "2026001", "curso");
        aluno.setId("aluno");
        disciplina = new Disciplina("ES101", "Algoritmos", 4, new BigDecimal("600"), "curso", "prof");
        disciplina.setId("disc");

        when(periodoMatriculaService.buscarPeriodoAberto())
                .thenReturn(new PeriodoMatricula(SEMESTRE, LocalDate.now(), LocalDate.now().plusDays(10)));
        when(alunoRepository.findById("aluno")).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("disc")).thenReturn(Optional.of(disciplina));
        when(curriculoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.of(new Curriculo(SEMESTRE, List.of("disc"))));
        when(matriculaRepository.findByAlunoIdAndSemestreAndStatus("aluno", SEMESTRE, StatusMatricula.ATIVA)).thenReturn(List.of());
        when(matriculaRepository.save(any(Matricula.class))).thenAnswer(i -> i.getArgument(0));
    }

    private List<Matricula> ativas(TipoMatricula tipo, int quantidade) {
        return IntStream.range(0, quantidade).mapToObj(i -> new Matricula("aluno", "outra" + i, SEMESTRE, tipo)).toList();
    }

    @Test
    void matriculaValidaEhSalvaENotificaACobranca() {
        Matricula matricula = service.matricular("aluno", "disc", TipoMatricula.OBRIGATORIA);

        assertEquals(StatusMatricula.ATIVA, matricula.getStatus());
        assertEquals(SEMESTRE, matricula.getSemestre());
        verify(sistemaCobranca).notificar("aluno", SEMESTRE);                 // RN07
    }

    @Test
    void naoMatriculaForaDoPeriodo() {
        when(periodoMatriculaService.buscarPeriodoAberto())
                .thenThrow(new RegraNegocioException("Não há período de matrículas aberto no momento"));

        assertThrows(RegraNegocioException.class, () -> service.matricular("aluno", "disc", TipoMatricula.OBRIGATORIA));
        verify(matriculaRepository, never()).save(any());
    }

    @Test
    void naoMatriculaEmDisciplinaForaDoCurriculo() {
        when(curriculoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.of(new Curriculo(SEMESTRE, List.of("x"))));

        RegraNegocioException e = assertThrows(RegraNegocioException.class,
                () -> service.matricular("aluno", "disc", TipoMatricula.OBRIGATORIA));
        assertTrue(e.getMessage().contains("currículo"));
    }

    @Test
    void naoMatriculaDuasVezesNaMesmaDisciplina() {
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus("aluno", "disc", SEMESTRE, StatusMatricula.ATIVA))
                .thenReturn(true);

        assertThrows(RegraNegocioException.class, () -> service.matricular("aluno", "disc", TipoMatricula.OBRIGATORIA));
    }

    @Test
    void naoPermiteQuintaObrigatoria() {
        when(matriculaRepository.findByAlunoIdAndSemestreAndStatus("aluno", SEMESTRE, StatusMatricula.ATIVA))
                .thenReturn(ativas(TipoMatricula.OBRIGATORIA, 4));

        RegraNegocioException e = assertThrows(RegraNegocioException.class,
                () -> service.matricular("aluno", "disc", TipoMatricula.OBRIGATORIA));
        assertTrue(e.getMessage().contains("4"));
    }

    @Test
    void naoPermiteTerceiraOptativa() {
        when(matriculaRepository.findByAlunoIdAndSemestreAndStatus("aluno", SEMESTRE, StatusMatricula.ATIVA))
                .thenReturn(ativas(TipoMatricula.OPTATIVA, 2));

        RegraNegocioException e = assertThrows(RegraNegocioException.class,
                () -> service.matricular("aluno", "disc", TipoMatricula.OPTATIVA));
        assertTrue(e.getMessage().contains("2"));
    }

    @Test
    void naoMatriculaEmDisciplinaCom60Alunos() {
        when(matriculaRepository.countByDisciplinaIdAndSemestreAndStatus("disc", SEMESTRE, StatusMatricula.ATIVA))
                .thenReturn(60L);

        RegraNegocioException e = assertThrows(RegraNegocioException.class,
                () -> service.matricular("aluno", "disc", TipoMatricula.OBRIGATORIA));
        assertTrue(e.getMessage().contains("Inscrições encerradas"));
    }

    @Test
    void cancelamentoNotificaACobranca() {
        Matricula matricula = new Matricula("aluno", "disc", SEMESTRE, TipoMatricula.OBRIGATORIA);
        matricula.setId("m1");
        when(matriculaRepository.findById("m1")).thenReturn(Optional.of(matricula));

        Matricula cancelada = service.cancelar("aluno", "m1");

        assertEquals(StatusMatricula.CANCELADA, cancelada.getStatus());
        verify(sistemaCobranca).notificar("aluno", SEMESTRE);
    }

    @Test
    void alunoNaoCancelaMatriculaDeOutroAluno() {
        Matricula matricula = new Matricula("outro", "disc", SEMESTRE, TipoMatricula.OBRIGATORIA);
        when(matriculaRepository.findById("m1")).thenReturn(Optional.of(matricula));

        assertThrows(RecursoNaoEncontradoException.class, () -> service.cancelar("aluno", "m1"));
    }
}
