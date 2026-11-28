package br.pucminas.sistemamatricula.exception;

/** Lançada quando o usuário ou a senha informados no login estão incorretos. */
public class CredenciaisInvalidasException extends RuntimeException {

    public CredenciaisInvalidasException() {
        super("Usuário ou senha inválidos");
    }
}
