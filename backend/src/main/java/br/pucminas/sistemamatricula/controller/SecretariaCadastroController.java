package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.dto.AlunoRequest;
import br.pucminas.sistemamatricula.dto.CursoRequest;
import br.pucminas.sistemamatricula.dto.DisciplinaRequest;
import br.pucminas.sistemamatricula.dto.ProfessorRequest;
import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Curso;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Professor;
import br.pucminas.sistemamatricula.service.CadastroUsuarioService;
import br.pucminas.sistemamatricula.service.CursoService;
import br.pucminas.sistemamatricula.service.DisciplinaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Cadastros mantidos pela secretaria (somente perfil SECRETARIA): UC08 a UC11. */
@RestController
@RequestMapping("/api/secretaria")
public class SecretariaCadastroController {

    private final CursoService cursoService;
    private final DisciplinaService disciplinaService;
    private final CadastroUsuarioService cadastroUsuarioService;

    public SecretariaCadastroController(CursoService cursoService,
                                        DisciplinaService disciplinaService,
                                        CadastroUsuarioService cadastroUsuarioService) {
        this.cursoService = cursoService;
        this.disciplinaService = disciplinaService;
        this.cadastroUsuarioService = cadastroUsuarioService;
    }

    // ----- UC08 - Cursos -----
    @GetMapping("/cursos")
    public List<Curso> listarCursos() {
        return cursoService.listar();
    }

    @PostMapping("/cursos")
    @ResponseStatus(HttpStatus.CREATED)
    public Curso criarCurso(@Valid @RequestBody CursoRequest request) {
        return cursoService.criar(request);
    }

    @PutMapping("/cursos/{id}")
    public Curso atualizarCurso(@PathVariable String id, @Valid @RequestBody CursoRequest request) {
        return cursoService.atualizar(id, request);
    }

    @DeleteMapping("/cursos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirCurso(@PathVariable String id) {
        cursoService.excluir(id);
    }

    // ----- UC09 - Disciplinas -----
    @GetMapping("/disciplinas")
    public List<Disciplina> listarDisciplinas() {
        return disciplinaService.listar();
    }

    @PostMapping("/disciplinas")
    @ResponseStatus(HttpStatus.CREATED)
    public Disciplina criarDisciplina(@Valid @RequestBody DisciplinaRequest request) {
        return disciplinaService.criar(request);
    }

    @PutMapping("/disciplinas/{id}")
    public Disciplina atualizarDisciplina(@PathVariable String id, @Valid @RequestBody DisciplinaRequest request) {
        return disciplinaService.atualizar(id, request);
    }

    @DeleteMapping("/disciplinas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirDisciplina(@PathVariable String id) {
        disciplinaService.excluir(id);
    }

    // ----- UC10 - Professores -----
    @GetMapping("/professores")
    public List<Professor> listarProfessores() {
        return cadastroUsuarioService.listarProfessores();
    }

    @PostMapping("/professores")
    @ResponseStatus(HttpStatus.CREATED)
    public Professor criarProfessor(@Valid @RequestBody ProfessorRequest request) {
        return cadastroUsuarioService.criarProfessor(request);
    }

    @PutMapping("/professores/{id}")
    public Professor atualizarProfessor(@PathVariable String id, @Valid @RequestBody ProfessorRequest request) {
        return cadastroUsuarioService.atualizarProfessor(id, request);
    }

    @DeleteMapping("/professores/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirProfessor(@PathVariable String id) {
        cadastroUsuarioService.excluirProfessor(id);
    }

    // ----- UC11 - Alunos -----
    @GetMapping("/alunos")
    public List<Aluno> listarAlunos() {
        return cadastroUsuarioService.listarAlunos();
    }

    @PostMapping("/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno criarAluno(@Valid @RequestBody AlunoRequest request) {
        return cadastroUsuarioService.criarAluno(request);
    }

    @PutMapping("/alunos/{id}")
    public Aluno atualizarAluno(@PathVariable String id, @Valid @RequestBody AlunoRequest request) {
        return cadastroUsuarioService.atualizarAluno(id, request);
    }

    @DeleteMapping("/alunos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirAluno(@PathVariable String id) {
        cadastroUsuarioService.excluirAluno(id);
    }
}
