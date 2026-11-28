package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.PeriodoMatricula;

/** Período mais recente (ou null se não houver) e se ele está aberto hoje para matrículas. */
public record PeriodoAtualResponse(PeriodoMatricula periodo, boolean aberto) {
}
