package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.Cobranca;

/**
 * Representa o sistema de cobranças da universidade (sistema externo).
 * RN07: é notificado pelo sistema de matrículas sempre que o aluno se matricula
 * ou cancela uma matrícula, para cobrar as disciplinas do semestre.
 */
public interface SistemaCobranca {

    Cobranca notificar(String alunoId, String semestre);
}
