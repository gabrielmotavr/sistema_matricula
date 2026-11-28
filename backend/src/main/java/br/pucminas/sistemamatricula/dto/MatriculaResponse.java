package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;

import java.time.LocalDateTime;

public record MatriculaResponse(
        String id,
        String semestre,
        TipoMatricula tipo,
        StatusMatricula status,
        LocalDateTime dataMatricula,
        DisciplinaResumo disciplina) {

    public static MatriculaResponse de(Matricula m, DisciplinaResumo disciplina) {
        return new MatriculaResponse(m.getId(), m.getSemestre(), m.getTipo(), m.getStatus(), m.getDataMatricula(), disciplina);
    }
}
