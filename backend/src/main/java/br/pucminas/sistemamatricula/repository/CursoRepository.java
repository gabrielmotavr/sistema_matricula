package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CursoRepository extends MongoRepository<Curso, String> {
}
