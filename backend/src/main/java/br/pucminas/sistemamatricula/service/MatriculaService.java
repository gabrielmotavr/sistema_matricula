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
import org.springframework.stereotype.Service;

import java.util.List;

/** Casos de uso do aluno: UC02, UC03, UC04 e UC05. */
@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final CurriculoRepository curriculoRepository;
    private final PeriodoMatriculaService periodoMatriculaService;
    private final SistemaCobranca sistemaCobranca;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            AlunoRepository alunoRepository,
                            DisciplinaRepository disciplinaRepository,
                            CurriculoRepository curriculoRepository,
                            PeriodoMatriculaService periodoMatriculaService,
                            SistemaCobranca sistemaCobranca) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.curriculoRepository = curriculoRepository;
        this.periodoMatriculaService = periodoMatriculaService;
        this.sistemaCobranca = sistemaCobranca;
    }

    /** UC02: disciplinas do currículo do semestre atual (período em andamento ou o mais recente). */
    public List<Disciplina> listarDisciplinasDisponiveis() {
        return periodoMatriculaService.buscarPeriodoAtual()
                .flatMap(p -> curriculoRepository.findBySemestre(p.getSemestre()))
                .map(c -> disciplinaRepository.findAllById(c.getDisciplinaIds()))
                .orElse(List.of());
    }

    /** UC03: matricula o aluno validando RN03, RN04, RN05, RN08 e RN09; depois notifica a cobrança (RN07). */
    public Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        PeriodoMatricula periodo = periodoMatriculaService.buscarPeriodoAberto();           // RN04
        String semestre = periodo.getSemestre();

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));
        Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada"));

        Curriculo curriculo = curriculoRepository.findBySemestre(semestre)
                .orElseThrow(() -> new RegraNegocioException("Não há currículo para o semestre " + semestre));
        if (!curriculo.contemDisciplina(disciplinaId)) {                                    // RN09
            throw new RegraNegocioException("A disciplina " + disciplina.getNome() + " não faz parte do currículo de " + semestre);
        }

        if (matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(       // RN08
                alunoId, disciplinaId, semestre, StatusMatricula.ATIVA)) {
            throw new RegraNegocioException("Você já está matriculado em " + disciplina.getNome());
        }

        List<Matricula> ativas = matriculaRepository
                .findByAlunoIdAndSemestreAndStatus(alunoId, semestre, StatusMatricula.ATIVA);
        if (!aluno.podeMatricular(tipo, ativas)) {                                          // RN03
            String descricao = tipo == TipoMatricula.OBRIGATORIA ? "obrigatórias" : "optativas";
            throw new RegraNegocioException("Limite atingido: no máximo " + Aluno.limite(tipo)
                    + " disciplinas " + descricao + " por semestre");
        }

        long totalMatriculados = matriculaRepository
                .countByDisciplinaIdAndSemestreAndStatus(disciplinaId, semestre, StatusMatricula.ATIVA);
        if (!disciplina.inscricoesAbertas(totalMatriculados)) {                             // RN05
            throw new RegraNegocioException("Inscrições encerradas para " + disciplina.getNome()
                    + ": a disciplina atingiu " + Disciplina.MAX_ALUNOS + " alunos");
        }

        Matricula matricula = matriculaRepository.save(new Matricula(alunoId, disciplinaId, semestre, tipo));
        sistemaCobranca.notificar(alunoId, semestre);                                       // RN07
        return matricula;
    }

    /** UC04: cancela uma matrícula do aluno durante o período (RN04) e notifica a cobrança (RN07). */
    public Matricula cancelar(String alunoId, String matriculaId) {
        Matricula matricula = matriculaRepository.findById(matriculaId)
                .filter(m -> m.getAlunoId().equals(alunoId))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Matrícula não encontrada"));

        PeriodoMatricula periodo = periodoMatriculaService.buscarPeriodoAberto();
        if (!periodo.getSemestre().equals(matricula.getSemestre())) {
            throw new RegraNegocioException("O período de matrículas do semestre " + matricula.getSemestre() + " já foi encerrado");
        }

        matricula.cancelar();
        Matricula salva = matriculaRepository.save(matricula);
        sistemaCobranca.notificar(alunoId, matricula.getSemestre());
        return salva;
    }

    /** UC05: matrículas do aluno no semestre. */
    public List<Matricula> listarMatriculasDoAluno(String alunoId, String semestre) {
        return matriculaRepository.findByAlunoIdAndSemestre(alunoId, semestre);
    }
}
