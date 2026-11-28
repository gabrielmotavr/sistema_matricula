package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CursoRepository extends MongoRepository<Curso, String> {

    List<Curso> findAllByOrderByNomeAsc();
}
