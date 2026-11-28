package br.pucminas.sistemamatricula.model;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UsuarioTest {

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    @Test
    void senhaCorretaDeveSerValidada() {
        Usuario usuario = new Professor("Ana", "ana", encoder.encode("segredo"), "Mestre");
        assertTrue(usuario.validarSenha("segredo", encoder));
    }

    @Test
    void senhaIncorretaOuVaziaDeveSerRecusada() {
        Usuario usuario = new Aluno("Bia", "bia", encoder.encode("segredo"), "123", null);
        assertFalse(usuario.validarSenha("errada", encoder));
        assertFalse(usuario.validarSenha(null, encoder));
    }

    @Test
    void senhaNaoDeveSerGuardadaEmTextoPuro() {
        Usuario usuario = new Secretaria("Sec", "sec", encoder.encode("segredo"));
        assertNotEquals("segredo", usuario.getSenha());
    }
}
