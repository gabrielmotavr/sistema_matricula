package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Disciplina;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface DisciplinaRepository extends MongoRepository<Disciplina, String> {

    List<Disciplina> findByProfessorId(String professorId);

    List<Disciplina> findByCursoId(String cursoId);

    Optional<Disciplina> findByCodigo(String codigo);

    boolean existsByCursoId(String cursoId);

    boolean existsByProfessorId(String professorId);

    List<Disciplina> findAllByOrderByCodigoAsc();
}
