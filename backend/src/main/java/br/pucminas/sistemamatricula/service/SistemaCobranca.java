package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.Cobranca;

import java.util.List;
import java.util.Optional;

/**
 * Representa o sistema de cobranças da universidade (sistema externo).
 * RN07: é notificado pelo sistema de matrículas sempre que o aluno se matricula
 * ou cancela uma matrícula, para cobrar as disciplinas do semestre.
 */
public interface SistemaCobranca {

    /** Recebe a notificação e recalcula a cobrança do aluno no semestre. */
    Cobranca notificar(String alunoId, String semestre);

    Optional<Cobranca> consultarDoAluno(String alunoId, String semestre);

    List<Cobranca> listarPorSemestre(String semestre);
}
