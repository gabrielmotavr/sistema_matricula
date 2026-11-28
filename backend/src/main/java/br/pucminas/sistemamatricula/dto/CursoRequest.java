package br.pucminas.sistemamatricula.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CursoRequest(
        @NotBlank(message = "Informe o nome do curso") String nome,
        @Positive(message = "O número de créditos deve ser maior que zero") int creditos) {
}
