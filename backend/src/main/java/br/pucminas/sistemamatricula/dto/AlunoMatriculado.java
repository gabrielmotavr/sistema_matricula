package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.Aluno;

/** Aluno exibido na lista do professor (UC07). */
public record AlunoMatriculado(String id, String nome, String matricula, String login) {

    public static AlunoMatriculado de(Aluno a) {
        return new AlunoMatriculado(a.getId(), a.getNome(), a.getMatricula(), a.getLogin());
    }
}
