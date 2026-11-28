package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Curriculo;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.model.enums.StatusDisciplina;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import br.pucminas.sistemamatricula.repository.PeriodoMatriculaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Testa UC13 (abrir período) e UC14/UC15 (encerrar período e ativar/cancelar disciplinas). */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class PeriodoMatriculaServiceTest {

    private static final String SEMESTRE = "2027/1";
    private static final LocalDate HOJE = LocalDate.of(2027, 1, 15);

    @Mock private PeriodoMatriculaRepository periodoRepository;
    @Mock private CurriculoRepository curriculoRepository;
    @Mock private DisciplinaRepository disciplinaRepository;
    @Mock private MatriculaRepository matriculaRepository;
    @Mock private SistemaCobranca sistemaCobranca;

    private PeriodoMatriculaService service;

    @BeforeEach
    void setUp() {
        Clock relogio = Clock.fixed(HOJE.atStartOfDay(ZoneId.of("America/Sao_Paulo")).toInstant(), ZoneId.of("America/Sao_Paulo"));
        service = new PeriodoMatriculaService(periodoRepository, curriculoRepository, disciplinaRepository,
                matriculaRepository, sistemaCobranca, relogio);
        when(periodoRepository.save(any(PeriodoMatricula.class))).thenAnswer(i -> i.getArgument(0));
    }

    private Disciplina disciplina(String id) {
        Disciplina d = new Disciplina(id, id, 4, BigDecimal.TEN, "curso", "prof");
        d.setId(id);
        return d;
    }

    private List<Matricula> matriculas(String disciplinaId, int quantidade) {
        return IntStream.range(0, quantidade)
                .mapToObj(i -> new Matricula("aluno-" + disciplinaId + "-" + i, disciplinaId, SEMESTRE, TipoMatricula.OBRIGATORIA))
                .toList();
    }

    @Test
    void encerrarAtivaDisciplinasCom3OuMaisAlunosECancelaAsDemais() {
        PeriodoMatricula periodo = new PeriodoMatricula(SEMESTRE, HOJE.minusDays(5), HOJE);
        periodo.setId("p1");
        Disciplina cheia = disciplina("cheia");
        Disciplina vazia = disciplina("vazia");
        List<Matricula> matriculasVazia = matriculas("vazia", 2);

        when(periodoRepository.findById("p1")).thenReturn(Optional.of(periodo));
        when(curriculoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.of(new Curriculo(SEMESTRE, List.of("cheia", "vazia"))));
        when(disciplinaRepository.findAllById(List.of("cheia", "vazia"))).thenReturn(List.of(cheia, vazia));
        when(matriculaRepository.findByDisciplinaIdAndSemestreAndStatus("cheia", SEMESTRE, StatusMatricula.ATIVA))
                .thenReturn(matriculas("cheia", 3));
        when(matriculaRepository.findByDisciplinaIdAndSemestreAndStatus("vazia", SEMESTRE, StatusMatricula.ATIVA))
                .thenReturn(matriculasVazia);

        PeriodoMatricula encerrado = service.encerrarPeriodo("p1");

        assertTrue(encerrado.isEncerrado());
        assertEquals(StatusDisciplina.ATIVA, cheia.getStatus());
        assertEquals(StatusDisciplina.CANCELADA, vazia.getStatus());
        assertTrue(matriculasVazia.stream().noneMatch(Matricula::estaAtiva));
        // Os alunos da disciplina cancelada têm a cobrança recalculada
        verify(sistemaCobranca).notificar("aluno-vazia-0", SEMESTRE);
        verify(sistemaCobranca).notificar("aluno-vazia-1", SEMESTRE);
        verify(sistemaCobranca, never()).notificar("aluno-cheia-0", SEMESTRE);
    }

    @Test
    void naoAbrePeriodoSemCurriculo() {
        when(periodoRepository.findFirstByEncerradoFalse()).thenReturn(Optional.empty());
        when(curriculoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.empty());

        RegraNegocioException e = assertThrows(RegraNegocioException.class,
                () -> service.abrirPeriodo(SEMESTRE, HOJE, HOJE.plusDays(10)));
        assertTrue(e.getMessage().contains("currículo"));
    }

    @Test
    void naoAbreDoisPeriodosAoMesmoTempo() {
        when(periodoRepository.findFirstByEncerradoFalse())
                .thenReturn(Optional.of(new PeriodoMatricula("2026/2", HOJE, HOJE.plusDays(5))));

        assertThrows(RegraNegocioException.class, () -> service.abrirPeriodo(SEMESTRE, HOJE, HOJE.plusDays(10)));
    }

    @Test
    void naoAbrePeriodoComDataFimAntesDoInicio() {
        assertThrows(RegraNegocioException.class, () -> service.abrirPeriodo(SEMESTRE, HOJE, HOJE.minusDays(1)));
    }

    @Test
    void abrirPeriodoColocaDisciplinasDoCurriculoEmMatricula() {
        Disciplina d = disciplina("d1");
        d.setStatus(StatusDisciplina.CANCELADA);
        when(periodoRepository.findFirstByEncerradoFalse()).thenReturn(Optional.empty());
        when(curriculoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.of(new Curriculo(SEMESTRE, List.of("d1"))));
        when(disciplinaRepository.findAllById(List.of("d1"))).thenReturn(List.of(d));

        PeriodoMatricula periodo = service.abrirPeriodo(SEMESTRE, HOJE, HOJE.plusDays(10));

        assertEquals(SEMESTRE, periodo.getSemestre());
        assertEquals(StatusDisciplina.EM_MATRICULA, d.getStatus());
    }

    @Test
    void periodoSoEstaAbertoDentroDasDatas() {
        assertTrue(service.estaAbertoHoje(new PeriodoMatricula(SEMESTRE, HOJE, HOJE)));
        assertFalse(service.estaAbertoHoje(new PeriodoMatricula(SEMESTRE, HOJE.plusDays(1), HOJE.plusDays(5))));
    }
}
