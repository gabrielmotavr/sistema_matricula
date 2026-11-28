package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Curriculo;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.PeriodoMatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;

/** UC12 - Gerar Currículo do Semestre. */
@Service
public class CurriculoService {

    private final CurriculoRepository curriculoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final PeriodoMatriculaRepository periodoRepository;

    public CurriculoService(CurriculoRepository curriculoRepository,
                            DisciplinaRepository disciplinaRepository,
                            PeriodoMatriculaRepository periodoRepository) {
        this.curriculoRepository = curriculoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.periodoRepository = periodoRepository;
    }

    public List<Curriculo> listar() {
        return curriculoRepository.findAllByOrderBySemestreDesc();
    }

    public Optional<Curriculo> buscarPorSemestre(String semestre) {
        return curriculoRepository.findBySemestre(semestre);
    }

    /**
     * Gera (ou atualiza) o currículo do semestre com as disciplinas escolhidas.
     * Depois que o período de matrículas do semestre é aberto, o currículo não pode mais ser alterado.
     */
    public Curriculo gerar(String semestre, List<String> disciplinaIds) {
        if (periodoRepository.existsBySemestre(semestre)) {
            throw new RegraNegocioException("O currículo de " + semestre + " não pode ser alterado: o período de matrículas já foi aberto");
        }
        List<String> ids = new ArrayList<>(new LinkedHashSet<>(disciplinaIds));
        if (ids.isEmpty()) {
            throw new RegraNegocioException("Selecione pelo menos uma disciplina");
        }
        if (disciplinaRepository.findAllById(ids).size() != ids.size()) {
            throw new RegraNegocioException("Uma ou mais disciplinas informadas não existem");
        }
        Curriculo curriculo = curriculoRepository.findBySemestre(semestre)
                .orElseGet(() -> new Curriculo(semestre, new ArrayList<>()));
        curriculo.setDisciplinaIds(ids);
        return curriculoRepository.save(curriculo);
    }
}
