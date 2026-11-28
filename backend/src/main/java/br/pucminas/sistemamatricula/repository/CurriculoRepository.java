package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.Curriculo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CurriculoRepository extends MongoRepository<Curriculo, String> {

    Optional<Curriculo> findBySemestre(String semestre);

    /** No MongoDB, a consulta por um valor em um campo lista encontra os currículos que contêm esse valor. */
    boolean existsByDisciplinaIds(String disciplinaId);

    List<Curriculo> findAllByOrderBySemestreDesc();
}
