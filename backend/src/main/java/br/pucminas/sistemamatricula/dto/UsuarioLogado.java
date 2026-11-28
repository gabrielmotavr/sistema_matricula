package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.Usuario;
import br.pucminas.sistemamatricula.model.enums.Perfil;
import org.springframework.security.oauth2.jwt.Jwt;

/** Dados do usuário autenticado (nunca inclui a senha). */
public record UsuarioLogado(String id, String nome, String login, Perfil perfil) {

    public static UsuarioLogado de(Usuario usuario) {
        return new UsuarioLogado(usuario.getId(), usuario.getNome(), usuario.getLogin(), usuario.getPerfil());
    }

    /** Monta o usuário a partir das informações gravadas no token JWT. */
    public static UsuarioLogado de(Jwt jwt) {
        return new UsuarioLogado(
                jwt.getSubject(),
                jwt.getClaimAsString("nome"),
                jwt.getClaimAsString("login"),
                Perfil.valueOf(jwt.getClaimAsString("perfil")));
    }
}
