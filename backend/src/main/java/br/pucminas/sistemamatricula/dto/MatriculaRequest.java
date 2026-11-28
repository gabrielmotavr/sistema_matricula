package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Pedido de matrícula do aluno: a disciplina e se ela é obrigatória (1ª opção) ou optativa. */
public record MatriculaRequest(
        @NotBlank(message = "Informe a disciplina") String disciplinaId,
        @NotNull(message = "Informe o tipo da matrícula") TipoMatricula tipo) {
}
