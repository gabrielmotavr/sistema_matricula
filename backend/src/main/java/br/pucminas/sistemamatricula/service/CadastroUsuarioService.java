package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.dto.AlunoRequest;
import br.pucminas.sistemamatricula.dto.ProfessorRequest;
import br.pucminas.sistemamatricula.exception.RecursoNaoEncontradoException;
import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Professor;
import br.pucminas.sistemamatricula.model.Usuario;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.CursoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import br.pucminas.sistemamatricula.repository.ProfessorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/** UC10 - Manter Professores e UC11 - Manter Alunos. */
@Service
public class CadastroUsuarioService {

    private static final int TAMANHO_MINIMO_SENHA = 6;

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;

    public CadastroUsuarioService(AlunoRepository alunoRepository,
                                  ProfessorRepository professorRepository,
                                  CursoRepository cursoRepository,
                                  DisciplinaRepository disciplinaRepository,
                                  MatriculaRepository matriculaRepository,
                                  AuthService authService,
                                  PasswordEncoder passwordEncoder) {
        this.alunoRepository = alunoRepository;
        this.professorRepository = professorRepository;
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.authService = authService;
        this.passwordEncoder = passwordEncoder;
    }

    // ----------------------------- Alunos -----------------------------

    public List<Aluno> listarAlunos() {
        return alunoRepository.findAllByOrderByNomeAsc();
    }

    public Aluno criarAluno(AlunoRequest request) {
        validarLogin(request.login(), null);
        validarMatricula(request.matricula(), null);
        validarCurso(request.cursoId());
        Aluno aluno = new Aluno(request.nome().trim(), request.login().trim(), criptografar(request.senha(), true),
                request.matricula().trim(), request.cursoId());
        return alunoRepository.save(aluno);
    }

    public Aluno atualizarAluno(String id, AlunoRequest request) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));
        validarLogin(request.login(), id);
        validarMatricula(request.matricula(), id);
        validarCurso(request.cursoId());
        aluno.setNome(request.nome().trim());
        aluno.setLogin(request.login().trim());
        aluno.setMatricula(request.matricula().trim());
        aluno.setCursoId(request.cursoId());
        atualizarSenha(aluno, request.senha());
        return alunoRepository.save(aluno);
    }

    public void excluirAluno(String id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));
        if (matriculaRepository.existsByAlunoIdAndStatus(id, StatusMatricula.ATIVA)) {
            throw new RegraNegocioException("Não é possível excluir: o aluno possui matrículas ativas");
        }
        alunoRepository.delete(aluno);
    }

    // --------------------------- Professores ---------------------------

    public List<Professor> listarProfessores() {
        return professorRepository.findAllByOrderByNomeAsc();
    }

    public Professor criarProfessor(ProfessorRequest request) {
        validarLogin(request.login(), null);
        Professor professor = new Professor(request.nome().trim(), request.login().trim(),
                criptografar(request.senha(), true), request.titulacao());
        return professorRepository.save(professor);
    }

    public Professor atualizarProfessor(String id, ProfessorRequest request) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Professor não encontrado"));
        validarLogin(request.login(), id);
        professor.setNome(request.nome().trim());
        professor.setLogin(request.login().trim());
        professor.setTitulacao(request.titulacao());
        atualizarSenha(professor, request.senha());
        return professorRepository.save(professor);
    }

    public void excluirProfessor(String id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Professor não encontrado"));
        if (disciplinaRepository.existsByProfessorId(id)) {
            throw new RegraNegocioException("Não é possível excluir: o professor é responsável por disciplinas");
        }
        professorRepository.delete(professor);
    }

    // ----------------------------- Apoio -----------------------------

    /** O login deve ser único entre alunos, professores e secretaria (idAtual = quem está sendo editado). */
    private void validarLogin(String login, String idAtual) {
        authService.buscarPorLogin(login.trim())
                .filter(u -> !u.getId().equals(idAtual))
                .ifPresent(u -> {
                    throw new RegraNegocioException("O login " + login.trim() + " já está em uso");
                });
    }

    private void validarMatricula(String matricula, String idAtual) {
        alunoRepository.findByMatricula(matricula.trim())
                .filter(a -> !a.getId().equals(idAtual))
                .ifPresent(a -> {
                    throw new RegraNegocioException("O número de matrícula " + matricula.trim() + " já está em uso");
                });
    }

    private void validarCurso(String cursoId) {
        if (!cursoRepository.existsById(cursoId)) {
            throw new RegraNegocioException("Curso informado não existe");
        }
    }

    private String criptografar(String senha, boolean obrigatoria) {
        if (senha == null || senha.isBlank()) {
            if (obrigatoria) {
                throw new RegraNegocioException("Informe a senha");
            }
            return null;
        }
        if (senha.length() < TAMANHO_MINIMO_SENHA) {
            throw new RegraNegocioException("A senha deve ter pelo menos " + TAMANHO_MINIMO_SENHA + " caracteres");
        }
        return passwordEncoder.encode(senha);
    }

    /** Na edição, a senha só muda se uma nova senha for informada. */
    private void atualizarSenha(Usuario usuario, String novaSenha) {
        String hash = criptografar(novaSenha, false);
        if (hash != null) {
            usuario.setSenha(hash);
        }
    }
}
