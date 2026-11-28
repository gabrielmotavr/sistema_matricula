package br.pucminas.sistemamatricula.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * RN07: registro enviado ao sistema de cobranças com as disciplinas
 * que o aluno deve pagar no semestre.
 */
@Document(collection = "cobrancas")
public class Cobranca {

    @Id
    private String id;
    private String alunoId;
    private String semestre;
    private List<String> disciplinaIds = new ArrayList<>();
    private BigDecimal valorTotal = BigDecimal.ZERO;
    private LocalDateTime dataNotificacao;

    public Cobranca() {
    }

    public Cobranca(String alunoId, String semestre) {
        this.alunoId = alunoId;
        this.semestre = semestre;
    }

    /** Recalcula as disciplinas e o valor total a partir das disciplinas matriculadas. */
    public void calcularValorTotal(List<Disciplina> disciplinas) {
        this.disciplinaIds = disciplinas.stream().map(Disciplina::getId).toList();
        this.valorTotal = disciplinas.stream()
                .map(Disciplina::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        this.dataNotificacao = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAlunoId() { return alunoId; }
    public void setAlunoId(String alunoId) { this.alunoId = alunoId; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public List<String> getDisciplinaIds() { return disciplinaIds; }
    public void setDisciplinaIds(List<String> disciplinaIds) { this.disciplinaIds = disciplinaIds; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
    public LocalDateTime getDataNotificacao() { return dataNotificacao; }
    public void setDataNotificacao(LocalDateTime dataNotificacao) { this.dataNotificacao = dataNotificacao; }
}
