package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.enums.StatusDisciplina;

import java.math.BigDecimal;

/** Disciplina com as informações calculadas para um semestre: alunos matriculados, vagas e professor. */
public record DisciplinaResumo(
        String id,
        String codigo,
        String nome,
        int creditos,
        BigDecimal valor,
        String cursoId,
        String professorId,
        String professorNome,
        StatusDisciplina status,
        long matriculados,
        long vagasRestantes,
        boolean inscricoesAbertas) {

    public static DisciplinaResumo de(Disciplina d, String professorNome, long matriculados) {
        return new DisciplinaResumo(d.getId(), d.getCodigo(), d.getNome(), d.getCreditos(), d.getValor(),
                d.getCursoId(), d.getProfessorId(), professorNome, d.getStatus(), matriculados,
                d.vagasRestantes(matriculados), d.inscricoesAbertas(matriculados));
    }
}
