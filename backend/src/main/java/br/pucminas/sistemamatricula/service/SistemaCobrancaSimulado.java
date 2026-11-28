package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.Cobranca;
import br.pucminas.sistemamatricula.repository.CobrancaRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

/**
 * Implementação simulada do sistema de cobranças: em vez de chamar um sistema externo,
 * grava a cobrança do aluno no semestre na coleção "cobrancas".
 */
@Service
public class SistemaCobrancaSimulado implements SistemaCobranca {

    private final CobrancaRepository cobrancaRepository;
    private final MatriculaRepository matriculaRepository;
    private final DisciplinaRepository disciplinaRepository;

    public SistemaCobrancaSimulado(CobrancaRepository cobrancaRepository,
                                   MatriculaRepository matriculaRepository,
                                   DisciplinaRepository disciplinaRepository) {
        this.cobrancaRepository = cobrancaRepository;
        this.matriculaRepository = matriculaRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    @Override
    public Cobranca notificar(String alunoId, String semestre) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }
}
