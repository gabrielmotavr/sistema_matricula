package br.pucminas.sistemamatricula.exception;

/** Lançada quando um registro (aluno, disciplina, curso...) não existe. */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
