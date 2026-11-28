package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.dto.CobrancaResponse;
import br.pucminas.sistemamatricula.dto.DisciplinaResumo;
import br.pucminas.sistemamatricula.dto.MatriculaRequest;
import br.pucminas.sistemamatricula.dto.MatriculaResponse;
import br.pucminas.sistemamatricula.dto.PeriodoAtualResponse;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.service.DisciplinaService;
import br.pucminas.sistemamatricula.service.MatriculaService;
import br.pucminas.sistemamatricula.service.PeriodoMatriculaService;
import br.pucminas.sistemamatricula.service.SistemaCobranca;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * Endpoints do aluno (somente perfil ALUNO). O id do aluno vem do token JWT,
 * então cada aluno só enxerga e altera as próprias matrículas.
 */
@RestController
@RequestMapping("/api/aluno")
public class AlunoController {

    private final MatriculaService matriculaService;
    private final PeriodoMatriculaService periodoService;
    private final DisciplinaService disciplinaService;
    private final SistemaCobranca sistemaCobranca;

    public AlunoController(MatriculaService matriculaService,
                           PeriodoMatriculaService periodoService,
                           DisciplinaService disciplinaService,
                           SistemaCobranca sistemaCobranca) {
        this.matriculaService = matriculaService;
        this.periodoService = periodoService;
        this.disciplinaService = disciplinaService;
        this.sistemaCobranca = sistemaCobranca;
    }

    @GetMapping("/periodo")
    public PeriodoAtualResponse periodo() {
        return periodoService.buscarPeriodoAtual()
                .map(p -> new PeriodoAtualResponse(p, periodoService.estaAbertoHoje(p)))
                .orElse(new PeriodoAtualResponse(null, false));
    }

    /** UC02 - Consultar disciplinas disponíveis. */
    @GetMapping("/disciplinas")
    public List<DisciplinaResumo> disciplinas() {
        return disciplinaService.resumir(matriculaService.listarDisciplinasDisponiveis(), semestreAtual());
    }

    /** UC05 - Consultar minhas matrículas. */
    @GetMapping("/matriculas")
    public List<MatriculaResponse> minhasMatriculas(@AuthenticationPrincipal Jwt jwt) {
        String semestre = semestreAtual();
        if (semestre == null) {
            return List.of();
        }
        List<Matricula> matriculas = matriculaService.listarMatriculasDoAluno(jwt.getSubject(), semestre);
        Map<String, DisciplinaResumo> disciplinas = disciplinaService.resumirPorId(
                matriculas.stream().map(Matricula::getDisciplinaId).distinct().toList(), semestre);
        return matriculas.stream()
                .sorted(Comparator.comparing(Matricula::getDataMatricula, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(m -> MatriculaResponse.de(m, disciplinas.get(m.getDisciplinaId())))
                .toList();
    }

    /** UC03 - Matricular-se em disciplina. */
    @PostMapping("/matriculas")
    public ResponseEntity<Matricula> matricular(@AuthenticationPrincipal Jwt jwt,
                                                @Valid @RequestBody MatriculaRequest request) {
        Matricula matricula = matriculaService.matricular(jwt.getSubject(), request.disciplinaId(), request.tipo());
        return ResponseEntity.status(HttpStatus.CREATED).body(matricula);
    }

    /** UC04 - Cancelar matrícula. */
    @DeleteMapping("/matriculas/{id}")
    public Matricula cancelar(@AuthenticationPrincipal Jwt jwt, @PathVariable String id) {
        return matriculaService.cancelar(jwt.getSubject(), id);
    }

    /** Valor que será cobrado do aluno no semestre (enviado ao sistema de cobranças). */
    @GetMapping("/cobranca")
    public ResponseEntity<CobrancaResponse> cobranca(@AuthenticationPrincipal Jwt jwt) {
        String semestre = semestreAtual();
        if (semestre == null) {
            return ResponseEntity.noContent().build();
        }
        return sistemaCobranca.consultarDoAluno(jwt.getSubject(), semestre)
                .map(c -> ResponseEntity.ok(CobrancaResponse.de(c, jwt.getClaimAsString("nome"),
                        disciplinaService.resumirPorId(c.getDisciplinaIds(), semestre).values().stream()
                                .map(DisciplinaResumo::nome).sorted().toList())))
                .orElse(ResponseEntity.noContent().build());
    }

    private String semestreAtual() {
        return periodoService.buscarPeriodoAtual().map(PeriodoMatricula::getSemestre).orElse(null);
    }
}
