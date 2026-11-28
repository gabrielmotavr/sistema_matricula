package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    List<Matricula> findByAlunoIdAndSemestre(String alunoId, String semestre);

    List<Matricula> findByAlunoIdAndSemestreAndStatus(String alunoId, String semestre, StatusMatricula status);

    List<Matricula> findByDisciplinaIdAndSemestreAndStatus(String disciplinaId, String semestre, StatusMatricula status);

    long countByDisciplinaIdAndSemestreAndStatus(String disciplinaId, String semestre, StatusMatricula status);

    boolean existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(String alunoId, String disciplinaId, String semestre, StatusMatricula status);

    boolean existsByDisciplinaIdAndStatus(String disciplinaId, StatusMatricula status);

    boolean existsByAlunoIdAndStatus(String alunoId, StatusMatricula status);
}
