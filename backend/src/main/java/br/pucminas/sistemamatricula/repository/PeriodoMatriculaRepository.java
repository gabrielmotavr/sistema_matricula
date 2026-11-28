package br.pucminas.sistemamatricula.repository;

import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PeriodoMatriculaRepository extends MongoRepository<PeriodoMatricula, String> {

    Optional<PeriodoMatricula> findFirstByEncerradoFalse();

    Optional<PeriodoMatricula> findFirstByOrderByDataInicioDesc();

    boolean existsBySemestre(String semestre);

    List<PeriodoMatricula> findAllByOrderByDataInicioDesc();
}
