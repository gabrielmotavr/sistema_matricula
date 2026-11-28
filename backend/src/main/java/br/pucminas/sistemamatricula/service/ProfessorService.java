package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Caso de uso do professor: UC07. */
@Service
public class ProfessorService {

    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;

    public ProfessorService(DisciplinaRepository disciplinaRepository,
                            MatriculaRepository matriculaRepository,
                            AlunoRepository alunoRepository) {
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
    }

    /** Disciplinas em que o professor é o responsável. */
    public List<Disciplina> listarDisciplinas(String professorId) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }

    /** UC07: alunos com matrícula ativa na disciplina no semestre informado. */
    public List<Aluno> listarAlunosMatriculados(String professorId, String disciplinaId, String semestre) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }
}
