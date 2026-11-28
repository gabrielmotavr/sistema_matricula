package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Curriculo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CurriculoRepository extends MongoRepository<Curriculo, String> {

    Optional<Curriculo> findBySemestre(String semestre);
}
