package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Professor;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ProfessorRepository extends MongoRepository<Professor, String> {

    Optional<Professor> findByLogin(String login);

    List<Professor> findAllByOrderByNomeAsc();
}
