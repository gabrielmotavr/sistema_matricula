package br.pucminas.sistemamatricula.dto;

/** Resposta do login: o token JWT e os dados básicos do usuário autenticado. */
public record LoginResponse(String token, UsuarioLogado usuario) {
}
