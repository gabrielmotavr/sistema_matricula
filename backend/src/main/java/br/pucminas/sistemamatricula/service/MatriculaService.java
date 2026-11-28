package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Matricula;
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

    /** UC02: disciplinas do currículo do semestre do período aberto. */
    public List<Disciplina> listarDisciplinasDisponiveis() {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }

    /** UC03: matricula o aluno validando RN03, RN04, RN05, RN08 e RN09; depois notifica a cobrança (RN07). */
    public Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }

    /** UC04: cancela uma matrícula do aluno durante o período (RN04) e notifica a cobrança (RN07). */
    public Matricula cancelar(String alunoId, String matriculaId) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }

    /** UC05: matrículas do aluno no semestre. */
    public List<Matricula> listarMatriculasDoAluno(String alunoId, String semestre) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }
}
