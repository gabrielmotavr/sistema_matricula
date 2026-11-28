package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import br.pucminas.sistemamatricula.repository.PeriodoMatriculaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

/** Casos de uso da secretaria: UC13, UC14 e UC15. */
@Service
public class PeriodoMatriculaService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final CurriculoRepository curriculoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;

    public PeriodoMatriculaService(PeriodoMatriculaRepository periodoRepository,
                                   CurriculoRepository curriculoRepository,
                                   DisciplinaRepository disciplinaRepository,
                                   MatriculaRepository matriculaRepository) {
        this.periodoRepository = periodoRepository;
        this.curriculoRepository = curriculoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
    }

    /** UC13: abre o período de matrículas de um semestre que já possui currículo. */
    public PeriodoMatricula abrirPeriodo(String semestre, LocalDate dataInicio, LocalDate dataFim) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }

    /** UC14 + UC15: encerra o período e ativa/cancela as disciplinas do currículo (RN06). */
    public PeriodoMatricula encerrarPeriodo(String periodoId) {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }

    /** Período atualmente aberto (não encerrado), usado para validar RN04. */
    public PeriodoMatricula buscarPeriodoAberto() {
        throw new UnsupportedOperationException("Não implementado (stub)");
    }
}
