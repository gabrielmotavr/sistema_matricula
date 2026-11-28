package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.Cobranca;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.repository.CobrancaRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementação simulada do sistema de cobranças: em vez de chamar um sistema externo,
 * grava a cobrança do aluno no semestre na coleção "cobrancas" e registra no log.
 */
@Service
public class SistemaCobrancaSimulado implements SistemaCobranca {

    private static final Logger log = LoggerFactory.getLogger(SistemaCobrancaSimulado.class);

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
        List<String> disciplinaIds = matriculaRepository
                .findByAlunoIdAndSemestreAndStatus(alunoId, semestre, StatusMatricula.ATIVA).stream()
                .map(Matricula::getDisciplinaId)
                .toList();
        List<Disciplina> disciplinas = disciplinaRepository.findAllById(disciplinaIds);

        Cobranca cobranca = cobrancaRepository.findByAlunoIdAndSemestre(alunoId, semestre)
                .orElseGet(() -> new Cobranca(alunoId, semestre));
        cobranca.calcularValorTotal(disciplinas);
        Cobranca salva = cobrancaRepository.save(cobranca);

        log.info("[Sistema de Cobranças] aluno={} semestre={} disciplinas={} valorTotal=R$ {}",
                alunoId, semestre, disciplinas.size(), salva.getValorTotal());
        return salva;
    }

    @Override
    public Optional<Cobranca> consultarDoAluno(String alunoId, String semestre) {
        return cobrancaRepository.findByAlunoIdAndSemestre(alunoId, semestre);
    }

    @Override
    public List<Cobranca> listarPorSemestre(String semestre) {
        return cobrancaRepository.findBySemestre(semestre);
    }
}
