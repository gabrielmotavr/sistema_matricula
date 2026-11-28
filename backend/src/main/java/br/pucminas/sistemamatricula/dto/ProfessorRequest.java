package br.pucminas.sistemamatricula.dto;

import jakarta.validation.constraints.NotBlank;

/** Cadastro/edição de professor. Na edição, a senha pode vir vazia para manter a atual. */
public record ProfessorRequest(
        @NotBlank(message = "Informe o nome") String nome,
        @NotBlank(message = "Informe o login") String login,
        String senha,
        String titulacao) {
}
