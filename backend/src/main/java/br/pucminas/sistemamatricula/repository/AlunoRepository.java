package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Aluno;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AlunoRepository extends MongoRepository<Aluno, String> {

    Optional<Aluno> findByLogin(String login);

    boolean existsByMatricula(String matricula);
}
