package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

/** RN04: período em que os alunos podem se matricular e cancelar matrículas. */
@Document(collection = "periodos_matricula")
public class PeriodoMatricula {

    @Id
    private String id;
    private String semestre;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private boolean encerrado;

    public PeriodoMatricula() {
    }

    public PeriodoMatricula(String semestre, LocalDate dataInicio, LocalDate dataFim) {
        this.semestre = semestre;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    /** O período está aberto se não foi encerrado e a data informada está entre o início e o fim. */
    public boolean estaAberto(LocalDate data) {
        return !encerrado && !data.isBefore(dataInicio) && !data.isAfter(dataFim);
    }

    /** Marca o período como encerrado. */
    public void encerrar() {
        if (encerrado) {
            throw new RegraNegocioException("O período de matrículas já está encerrado");
        }
        this.encerrado = true;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public boolean isEncerrado() { return encerrado; }
    public void setEncerrado(boolean encerrado) { this.encerrado = encerrado; }
}
