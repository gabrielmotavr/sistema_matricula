package br.pucminas.sistemamatricula.exception;

/** Lançada quando uma regra de negócio é violada (ex.: limite de matrículas, período fechado). */
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
