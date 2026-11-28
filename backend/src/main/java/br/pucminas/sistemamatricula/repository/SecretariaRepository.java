package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Secretaria;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SecretariaRepository extends MongoRepository<Secretaria, String> {

    Optional<Secretaria> findByLogin(String login);
}
