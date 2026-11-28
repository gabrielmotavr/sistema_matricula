package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.dto.CursoRequest;
import br.pucminas.sistemamatricula.exception.RecursoNaoEncontradoException;
import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Curso;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.CursoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** UC08 - Manter Cursos. */
@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AlunoRepository alunoRepository;

    public CursoService(CursoRepository cursoRepository,
                        DisciplinaRepository disciplinaRepository,
                        AlunoRepository alunoRepository) {
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.alunoRepository = alunoRepository;
    }

    public List<Curso> listar() {
        return cursoRepository.findAllByOrderByNomeAsc();
    }

    public Curso buscar(String id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado"));
    }

    public Curso criar(CursoRequest request) {
        return cursoRepository.save(new Curso(request.nome().trim(), request.creditos()));
    }

    public Curso atualizar(String id, CursoRequest request) {
        Curso curso = buscar(id);
        curso.setNome(request.nome().trim());
        curso.setCreditos(request.creditos());
        return cursoRepository.save(curso);
    }

    public void excluir(String id) {
        Curso curso = buscar(id);
        if (disciplinaRepository.existsByCursoId(id)) {
            throw new RegraNegocioException("Não é possível excluir: o curso possui disciplinas");
        }
        if (alunoRepository.existsByCursoId(id)) {
            throw new RegraNegocioException("Não é possível excluir: o curso possui alunos");
        }
        cursoRepository.delete(curso);
    }
}
