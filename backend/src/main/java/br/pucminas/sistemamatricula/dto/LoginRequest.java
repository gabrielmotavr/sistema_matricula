package br.pucminas.sistemamatricula.dto;

import jakarta.validation.constraints.NotBlank;

/** Dados enviados pela tela de login. */
public record LoginRequest(
        @NotBlank(message = "Informe o usuário") String login,
        @NotBlank(message = "Informe a senha") String senha) {
}
