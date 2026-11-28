package br.pucminas.sistemamatricula.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/** Currículo gerado pela secretaria para cada semestre (ex.: 2027/1). */
@Document(collection = "curriculos")
public class Curriculo {

    @Id
    private String id;
    @Indexed(unique = true)
    private String semestre;
    private List<String> disciplinaIds = new ArrayList<>();

    public Curriculo() {
    }

    public Curriculo(String semestre, List<String> disciplinaIds) {
        this.semestre = semestre;
        this.disciplinaIds = disciplinaIds;
    }

    /** RN09: o aluno só pode se matricular em disciplinas do currículo do semestre. */
    public boolean contemDisciplina(String disciplinaId) {
        return disciplinaIds != null && disciplinaIds.contains(disciplinaId);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public List<String> getDisciplinaIds() { return disciplinaIds; }
    public void setDisciplinaIds(List<String> disciplinaIds) { this.disciplinaIds = disciplinaIds; }
}
