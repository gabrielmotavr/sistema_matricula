package br.pucminas.sistemamatricula.dto;

import jakarta.validation.constraints.NotBlank;

/** Cadastro/edição de aluno. Na edição, a senha pode vir vazia para manter a atual. */
public record AlunoRequest(
        @NotBlank(message = "Informe o nome") String nome,
        @NotBlank(message = "Informe o login") String login,
        String senha,
        @NotBlank(message = "Informe o número de matrícula") String matricula,
        @NotBlank(message = "Informe o curso") String cursoId) {
}
