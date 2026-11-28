package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.exception.RecursoNaoEncontradoException;
import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Curriculo;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.model.enums.StatusDisciplina;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import br.pucminas.sistemamatricula.repository.PeriodoMatriculaRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/** Casos de uso da secretaria: UC13, UC14 e UC15. */
@Service
public class PeriodoMatriculaService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final CurriculoRepository curriculoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final SistemaCobranca sistemaCobranca;
    private final Clock clock;

    public PeriodoMatriculaService(PeriodoMatriculaRepository periodoRepository,
                                   CurriculoRepository curriculoRepository,
                                   DisciplinaRepository disciplinaRepository,
                                   MatriculaRepository matriculaRepository,
                                   SistemaCobranca sistemaCobranca,
                                   Clock clock) {
        this.periodoRepository = periodoRepository;
        this.curriculoRepository = curriculoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.sistemaCobranca = sistemaCobranca;
        this.clock = clock;
    }

    /**
     * UC13: abre o período de matrículas de um semestre que já possui currículo.
     * Só pode existir um período não encerrado por vez, e cada semestre tem um único período.
     */
    public PeriodoMatricula abrirPeriodo(String semestre, LocalDate dataInicio, LocalDate dataFim) {
        if (dataFim.isBefore(dataInicio)) {
            throw new RegraNegocioException("A data de fim deve ser igual ou posterior à data de início");
        }
        if (periodoRepository.findFirstByEncerradoFalse().isPresent()) {
            throw new RegraNegocioException("Já existe um período de matrículas em andamento. Encerre-o antes de abrir outro");
        }
        if (periodoRepository.existsBySemestre(semestre)) {
            throw new RegraNegocioException("Já existe um período de matrículas para o semestre " + semestre);
        }
        Curriculo curriculo = curriculoRepository.findBySemestre(semestre)
                .orElseThrow(() -> new RegraNegocioException("Gere o currículo do semestre " + semestre + " antes de abrir o período"));
        if (curriculo.getDisciplinaIds().isEmpty()) {
            throw new RegraNegocioException("O currículo do semestre " + semestre + " não possui disciplinas");
        }

        // As disciplinas ofertadas voltam a receber matrículas
        List<Disciplina> disciplinas = disciplinaRepository.findAllById(curriculo.getDisciplinaIds());
        disciplinas.forEach(d -> d.setStatus(StatusDisciplina.EM_MATRICULA));
        disciplinaRepository.saveAll(disciplinas);

        return periodoRepository.save(new PeriodoMatricula(semestre, dataInicio, dataFim));
    }

    /**
     * UC14 + UC15 (RN06): encerra o período. Cada disciplina do currículo com pelo menos 3 alunos fica ATIVA;
     * as demais ficam CANCELADAS, suas matrículas são canceladas e o sistema de cobranças é notificado.
     */
    public PeriodoMatricula encerrarPeriodo(String periodoId) {
        PeriodoMatricula periodo = periodoRepository.findById(periodoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Período de matrículas não encontrado"));
        periodo.encerrar();

        Curriculo curriculo = curriculoRepository.findBySemestre(periodo.getSemestre())
                .orElseThrow(() -> new RegraNegocioException("Currículo do semestre " + periodo.getSemestre() + " não encontrado"));
        String semestre = periodo.getSemestre();
        Set<String> alunosAfetados = new LinkedHashSet<>();

        List<Disciplina> disciplinas = disciplinaRepository.findAllById(curriculo.getDisciplinaIds());
        for (Disciplina disciplina : disciplinas) {
            List<Matricula> matriculas = matriculaRepository
                    .findByDisciplinaIdAndSemestreAndStatus(disciplina.getId(), semestre, StatusMatricula.ATIVA);
            StatusDisciplina situacao = disciplina.definirSituacaoFinal(matriculas.size());
            if (situacao == StatusDisciplina.CANCELADA && !matriculas.isEmpty()) {
                matriculas.forEach(Matricula::cancelar);
                matriculaRepository.saveAll(matriculas);
                matriculas.forEach(m -> alunosAfetados.add(m.getAlunoId()));
            }
        }
        disciplinaRepository.saveAll(disciplinas);
        PeriodoMatricula salvo = periodoRepository.save(periodo);

        // Quem teve disciplina cancelada tem a cobrança recalculada
        alunosAfetados.forEach(alunoId -> sistemaCobranca.notificar(alunoId, semestre));
        return salvo;
    }

    /** Período atualmente aberto (não encerrado e dentro das datas), usado para validar RN04. */
    public PeriodoMatricula buscarPeriodoAberto() {
        return periodoRepository.findFirstByEncerradoFalse()
                .filter(this::estaAbertoHoje)
                .orElseThrow(() -> new RegraNegocioException("Não há período de matrículas aberto no momento"));
    }

    /** Período em andamento ou, se não houver, o mais recente. Define o semestre exibido nas telas. */
    public Optional<PeriodoMatricula> buscarPeriodoAtual() {
        return periodoRepository.findFirstByEncerradoFalse()
                .or(periodoRepository::findFirstByOrderByDataInicioDesc);
    }

    public boolean estaAbertoHoje(PeriodoMatricula periodo) {
        return periodo.estaAberto(LocalDate.now(clock));
    }

    public List<PeriodoMatricula> listarPeriodos() {
        return periodoRepository.findAllByOrderByDataInicioDesc();
    }
}
