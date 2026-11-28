package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.dto.AlunoMatriculado;
import br.pucminas.sistemamatricula.dto.DisciplinaResumo;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.service.DisciplinaService;
import br.pucminas.sistemamatricula.service.PeriodoMatriculaService;
import br.pucminas.sistemamatricula.service.ProfessorService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Endpoints do professor (somente perfil PROFESSOR). */
@RestController
@RequestMapping("/api/professor")
public class ProfessorController {

    private final ProfessorService professorService;
    private final DisciplinaService disciplinaService;
    private final PeriodoMatriculaService periodoService;

    public ProfessorController(ProfessorService professorService,
                               DisciplinaService disciplinaService,
                               PeriodoMatriculaService periodoService) {
        this.professorService = professorService;
        this.disciplinaService = disciplinaService;
        this.periodoService = periodoService;
    }

    /** Semestres que podem ser consultados (um por período de matrículas). */
    @GetMapping("/semestres")
    public List<String> semestres() {
        return periodoService.listarPeriodos().stream().map(PeriodoMatricula::getSemestre).toList();
    }

    /** Disciplinas do professor com a quantidade de alunos no semestre (padrão: semestre atual). */
    @GetMapping("/disciplinas")
    public List<DisciplinaResumo> disciplinas(@AuthenticationPrincipal Jwt jwt,
                                              @RequestParam(required = false) String semestre) {
        return disciplinaService.resumir(professorService.listarDisciplinas(jwt.getSubject()), semestreOuAtual(semestre));
    }

    /** UC07 - Consultar alunos matriculados por disciplina. */
    @GetMapping("/disciplinas/{id}/alunos")
    public List<AlunoMatriculado> alunos(@AuthenticationPrincipal Jwt jwt,
                                         @PathVariable String id,
                                         @RequestParam(required = false) String semestre) {
        String sem = semestreOuAtual(semestre);
        if (sem == null) {
            return List.of();
        }
        return professorService.listarAlunosMatriculados(jwt.getSubject(), id, sem).stream()
                .map(AlunoMatriculado::de)
                .toList();
    }

    private String semestreOuAtual(String semestre) {
        if (semestre != null && !semestre.isBlank()) {
            return semestre;
        }
        return periodoService.buscarPeriodoAtual().map(PeriodoMatricula::getSemestre).orElse(null);
    }
}
