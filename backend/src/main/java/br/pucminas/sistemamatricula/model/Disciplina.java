package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.model.enums.StatusDisciplina;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "disciplinas")
public class Disciplina {

    /** RN05: número máximo de alunos inscritos. */
    public static final int MAX_ALUNOS = 60;
    /** RN06: número mínimo de alunos para a disciplina ficar ativa. */
    public static final int MIN_ALUNOS = 3;

    @Id
    private String id;
    @Indexed(unique = true)
    private String codigo;
    private String nome;
    private int creditos;
    private BigDecimal valor;
    private String cursoId;
    private String professorId;
    private StatusDisciplina status = StatusDisciplina.EM_MATRICULA;

    public Disciplina() {
    }

    public Disciplina(String codigo, String nome, int creditos, BigDecimal valor, String cursoId, String professorId) {
        this.codigo = codigo;
        this.nome = nome;
        this.creditos = creditos;
        this.valor = valor;
        this.cursoId = cursoId;
        this.professorId = professorId;
    }

    /** RN05: as inscrições ficam abertas enquanto a disciplina tiver menos de 60 alunos. */
    public boolean inscricoesAbertas(long totalMatriculados) {
        return status == StatusDisciplina.EM_MATRICULA && totalMatriculados < MAX_ALUNOS;
    }

    /** Quantidade de vagas que ainda restam na disciplina. */
    public long vagasRestantes(long totalMatriculados) {
        return Math.max(0, MAX_ALUNOS - totalMatriculados);
    }

    /** RN06: ao final do período, define se a disciplina fica ATIVA ou CANCELADA. */
    public StatusDisciplina definirSituacaoFinal(long totalMatriculados) {
        this.status = totalMatriculados >= MIN_ALUNOS ? StatusDisciplina.ATIVA : StatusDisciplina.CANCELADA;
        return this.status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public String getCursoId() { return cursoId; }
    public void setCursoId(String cursoId) { this.cursoId = cursoId; }
    public String getProfessorId() { return professorId; }
    public void setProfessorId(String professorId) { this.professorId = professorId; }
    public StatusDisciplina getStatus() { return status; }
    public void setStatus(StatusDisciplina status) { this.status = status; }
}
