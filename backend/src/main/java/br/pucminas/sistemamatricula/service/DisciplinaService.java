package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.dto.DisciplinaRequest;
import br.pucminas.sistemamatricula.dto.DisciplinaResumo;
import br.pucminas.sistemamatricula.exception.RecursoNaoEncontradoException;
import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Curso;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Professor;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.CursoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import br.pucminas.sistemamatricula.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** UC09 - Manter Disciplinas, e montagem do resumo de disciplinas usado nas telas. */
@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final CursoRepository cursoRepository;
    private final ProfessorRepository professorRepository;
    private final MatriculaRepository matriculaRepository;
    private final CurriculoRepository curriculoRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository,
                             CursoRepository cursoRepository,
                             ProfessorRepository professorRepository,
                             MatriculaRepository matriculaRepository,
                             CurriculoRepository curriculoRepository) {
        this.disciplinaRepository = disciplinaRepository;
        this.cursoRepository = cursoRepository;
        this.professorRepository = professorRepository;
        this.matriculaRepository = matriculaRepository;
        this.curriculoRepository = curriculoRepository;
    }

    public List<Disciplina> listar() {
        return disciplinaRepository.findAllByOrderByCodigoAsc();
    }

    public Disciplina buscar(String id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada"));
    }

    public Disciplina criar(DisciplinaRequest request) {
        String codigo = request.codigo().trim().toUpperCase();
        if (disciplinaRepository.findByCodigo(codigo).isPresent()) {
            throw new RegraNegocioException("Já existe uma disciplina com o código " + codigo);
        }
        Curso curso = buscarCurso(request.cursoId());
        validarProfessor(request.professorId());

        Disciplina disciplina = disciplinaRepository.save(new Disciplina(codigo, request.nome().trim(),
                request.creditos(), request.valor(), curso.getId(), request.professorId()));
        curso.adicionarDisciplina(disciplina.getId());
        cursoRepository.save(curso);
        return disciplina;
    }

    public Disciplina atualizar(String id, DisciplinaRequest request) {
        Disciplina disciplina = buscar(id);
        String codigo = request.codigo().trim().toUpperCase();
        disciplinaRepository.findByCodigo(codigo)
                .filter(outra -> !outra.getId().equals(id))
                .ifPresent(outra -> {
                    throw new RegraNegocioException("Já existe uma disciplina com o código " + codigo);
                });
        Curso novoCurso = buscarCurso(request.cursoId());
        validarProfessor(request.professorId());

        // Se mudou de curso, sai da lista do curso antigo e entra na do novo
        if (!novoCurso.getId().equals(disciplina.getCursoId())) {
            cursoRepository.findById(disciplina.getCursoId()).ifPresent(antigo -> {
                antigo.removerDisciplina(id);
                cursoRepository.save(antigo);
            });
            novoCurso.adicionarDisciplina(id);
            cursoRepository.save(novoCurso);
        }

        disciplina.setCodigo(codigo);
        disciplina.setNome(request.nome().trim());
        disciplina.setCreditos(request.creditos());
        disciplina.setValor(request.valor());
        disciplina.setCursoId(novoCurso.getId());
        disciplina.setProfessorId(request.professorId());
        return disciplinaRepository.save(disciplina);
    }

    public void excluir(String id) {
        Disciplina disciplina = buscar(id);
        if (matriculaRepository.existsByDisciplinaIdAndStatus(id, StatusMatricula.ATIVA)) {
            throw new RegraNegocioException("Não é possível excluir: a disciplina possui alunos matriculados");
        }
        if (curriculoRepository.existsByDisciplinaIds(id)) {
            throw new RegraNegocioException("Não é possível excluir: a disciplina faz parte de um currículo");
        }
        cursoRepository.findById(disciplina.getCursoId()).ifPresent(curso -> {
            curso.removerDisciplina(id);
            cursoRepository.save(curso);
        });
        disciplinaRepository.delete(disciplina);
    }

    /** Número de alunos com matrícula ativa na disciplina no semestre. */
    public long contarMatriculados(String disciplinaId, String semestre) {
        if (semestre == null) {
            return 0;
        }
        return matriculaRepository.countByDisciplinaIdAndSemestreAndStatus(disciplinaId, semestre, StatusMatricula.ATIVA);
    }

    /** Monta o resumo (professor, matriculados, vagas) das disciplinas para o semestre informado. */
    public List<DisciplinaResumo> resumir(List<Disciplina> disciplinas, String semestre) {
        Map<String, String> nomesProfessores = professorRepository.findAll().stream()
                .collect(Collectors.toMap(Professor::getId, Professor::getNome));
        return disciplinas.stream()
                .sorted(Comparator.comparing(Disciplina::getCodigo))
                .map(d -> DisciplinaResumo.de(d, nomesProfessores.getOrDefault(d.getProfessorId(), "-"),
                        contarMatriculados(d.getId(), semestre)))
                .toList();
    }

    /** Resumo indexado por id, útil para montar as matrículas do aluno. */
    public Map<String, DisciplinaResumo> resumirPorId(List<String> disciplinaIds, String semestre) {
        return resumir(disciplinaRepository.findAllById(disciplinaIds), semestre).stream()
                .collect(Collectors.toMap(DisciplinaResumo::id, Function.identity()));
    }

    private Curso buscarCurso(String cursoId) {
        return cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RegraNegocioException("Curso informado não existe"));
    }

    private void validarProfessor(String professorId) {
        if (!professorRepository.existsById(professorId)) {
            throw new RegraNegocioException("Professor informado não existe");
        }
    }
}
