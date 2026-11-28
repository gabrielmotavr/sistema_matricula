package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.model.enums.Perfil;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "alunos")
public class Aluno extends Usuario {

    /** RN03: limites de matrículas por semestre. */
    public static final int MAX_OBRIGATORIAS = 4;
    public static final int MAX_OPTATIVAS = 2;

    @Indexed(unique = true)
    private String matricula;
    private String cursoId;

    public Aluno() {
    }

    public Aluno(String nome, String login, String senha, String matricula, String cursoId) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.cursoId = cursoId;
    }

    @Override
    public Perfil getPerfil() {
        return Perfil.ALUNO;
    }

    /**
     * RN03: verifica se o aluno ainda pode se matricular em uma disciplina do tipo informado,
     * considerando as matrículas ativas que ele já possui no semestre.
     */
    public boolean podeMatricular(TipoMatricula tipo, List<Matricula> matriculasAtivas) {
        long jaMatriculadas = matriculasAtivas.stream()
                .filter(Matricula::estaAtiva)
                .filter(m -> m.getTipo() == tipo)
                .count();
        return jaMatriculadas < limite(tipo);
    }

    /** Quantidade máxima de matrículas permitidas para o tipo informado (RN03). */
    public static int limite(TipoMatricula tipo) {
        return tipo == TipoMatricula.OBRIGATORIA ? MAX_OBRIGATORIAS : MAX_OPTATIVAS;
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getCursoId() { return cursoId; }
    public void setCursoId(String cursoId) { this.cursoId = cursoId; }
}
