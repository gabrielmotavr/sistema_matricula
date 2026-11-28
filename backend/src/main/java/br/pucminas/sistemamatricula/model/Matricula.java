package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/** Matrícula de um aluno em uma disciplina em um semestre. */
@Document(collection = "matriculas")
public class Matricula {

    @Id
    private String id;
    private String alunoId;
    private String disciplinaId;
    private String semestre;
    private TipoMatricula tipo;
    private StatusMatricula status = StatusMatricula.ATIVA;
    private LocalDateTime dataMatricula;

    public Matricula() {
    }

    public Matricula(String alunoId, String disciplinaId, String semestre, TipoMatricula tipo) {
        this.alunoId = alunoId;
        this.disciplinaId = disciplinaId;
        this.semestre = semestre;
        this.tipo = tipo;
        this.dataMatricula = LocalDateTime.now();
    }

    public void cancelar() {
        if (status == StatusMatricula.CANCELADA) {
            throw new RegraNegocioException("Esta matrícula já está cancelada");
        }
        this.status = StatusMatricula.CANCELADA;
    }

    public boolean estaAtiva() {
        return status == StatusMatricula.ATIVA;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAlunoId() { return alunoId; }
    public void setAlunoId(String alunoId) { this.alunoId = alunoId; }
    public String getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(String disciplinaId) { this.disciplinaId = disciplinaId; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public TipoMatricula getTipo() { return tipo; }
    public void setTipo(TipoMatricula tipo) { this.tipo = tipo; }
    public StatusMatricula getStatus() { return status; }
    public void setStatus(StatusMatricula status) { this.status = status; }
    public LocalDateTime getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(LocalDateTime dataMatricula) { this.dataMatricula = dataMatricula; }
}
