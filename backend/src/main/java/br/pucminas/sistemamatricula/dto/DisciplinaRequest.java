package br.pucminas.sistemamatricula.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record DisciplinaRequest(
        @NotBlank(message = "Informe o código da disciplina") String codigo,
        @NotBlank(message = "Informe o nome da disciplina") String nome,
        @Positive(message = "O número de créditos deve ser maior que zero") int creditos,
        @NotNull(message = "Informe o valor da disciplina")
        @DecimalMin(value = "0.0", message = "O valor não pode ser negativo") BigDecimal valor,
        @NotBlank(message = "Informe o curso") String cursoId,
        @NotBlank(message = "Informe o professor") String professorId) {
}
