package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.dto.CobrancaResponse;
import br.pucminas.sistemamatricula.dto.CurriculoRequest;
import br.pucminas.sistemamatricula.dto.DisciplinaResumo;
import br.pucminas.sistemamatricula.dto.PeriodoAtualResponse;
import br.pucminas.sistemamatricula.dto.PeriodoRequest;
import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Curriculo;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.service.CurriculoService;
import br.pucminas.sistemamatricula.service.DisciplinaService;
import br.pucminas.sistemamatricula.service.PeriodoMatriculaService;
import br.pucminas.sistemamatricula.service.SistemaCobranca;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Currículo, período de matrículas e cobranças (somente perfil SECRETARIA): UC12 a UC15. */
@RestController
@RequestMapping("/api/secretaria")
public class SecretariaMatriculaController {

    private final CurriculoService curriculoService;
    private final PeriodoMatriculaService periodoService;
    private final DisciplinaService disciplinaService;
    private final SistemaCobranca sistemaCobranca;
    private final AlunoRepository alunoRepository;

    public SecretariaMatriculaController(CurriculoService curriculoService,
                                         PeriodoMatriculaService periodoService,
                                         DisciplinaService disciplinaService,
                                         SistemaCobranca sistemaCobranca,
                                         AlunoRepository alunoRepository) {
        this.curriculoService = curriculoService;
        this.periodoService = periodoService;
        this.disciplinaService = disciplinaService;
        this.sistemaCobranca = sistemaCobranca;
        this.alunoRepository = alunoRepository;
    }

    // ----- UC12 - Currículo -----
    @GetMapping("/curriculos")
    public List<Curriculo> listarCurriculos() {
        return curriculoService.listar();
    }

    @PostMapping("/curriculos")
    public Curriculo gerarCurriculo(@Valid @RequestBody CurriculoRequest request) {
        return curriculoService.gerar(request.semestre(), request.disciplinaIds());
    }

    // ----- UC13 / UC14 - Período de matrículas -----
    @GetMapping("/periodos")
    public List<PeriodoMatricula> listarPeriodos() {
        return periodoService.listarPeriodos();
    }

    @GetMapping("/periodos/atual")
    public PeriodoAtualResponse periodoAtual() {
        return periodoService.buscarPeriodoAtual()
                .map(p -> new PeriodoAtualResponse(p, periodoService.estaAbertoHoje(p)))
                .orElse(new PeriodoAtualResponse(null, false));
    }

    @PostMapping("/periodos")
    @ResponseStatus(HttpStatus.CREATED)
    public PeriodoMatricula abrirPeriodo(@Valid @RequestBody PeriodoRequest request) {
        return periodoService.abrirPeriodo(request.semestre(), request.dataInicio(), request.dataFim());
    }

    @PostMapping("/periodos/{id}/encerrar")
    public PeriodoMatricula encerrarPeriodo(@PathVariable String id) {
        return periodoService.encerrarPeriodo(id);
    }

    /** Acompanhamento: disciplinas do currículo do semestre com matriculados, vagas e situação. */
    @GetMapping("/acompanhamento")
    public List<DisciplinaResumo> acompanhamento(@RequestParam String semestre) {
        return curriculoService.buscarPorSemestre(semestre)
                .map(c -> disciplinaService.resumir(
                        c.getDisciplinaIds().stream().map(disciplinaService::buscar).toList(), semestre))
                .orElse(List.of());
    }

    // ----- Cobranças enviadas ao sistema de cobranças -----
    @GetMapping("/cobrancas")
    public List<CobrancaResponse> cobrancas(@RequestParam String semestre) {
        Map<String, String> nomesAlunos = alunoRepository.findAll().stream()
                .collect(Collectors.toMap(Aluno::getId, Aluno::getNome));
        return sistemaCobranca.listarPorSemestre(semestre).stream()
                .map(c -> CobrancaResponse.de(c, nomesAlunos.getOrDefault(c.getAlunoId(), "-"),
                        disciplinaService.resumirPorId(c.getDisciplinaIds(), semestre).values().stream()
                                .map(DisciplinaResumo::nome).sorted().toList()))
                .sorted(Comparator.comparing(CobrancaResponse::alunoNome))
                .toList();
    }
}
