package br.pucminas.sistemamatricula.model.enums;

/**
 * EM_MATRICULA: período de matrículas em andamento.
 * ATIVA: ao final do período tinha pelo menos 3 alunos (RN06).
 * CANCELADA: ao final do período tinha menos de 3 alunos (RN06).
 */
public enum StatusDisciplina {
    EM_MATRICULA,
    ATIVA,
    CANCELADA
}
