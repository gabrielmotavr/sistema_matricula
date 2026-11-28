package br.pucminas.sistemamatricula.dto;

import br.pucminas.sistemamatricula.model.Cobranca;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Cobrança enviada ao sistema de cobranças, com o nome do aluno e das disciplinas. */
public record CobrancaResponse(
        String id,
        String alunoId,
        String alunoNome,
        String semestre,
        List<String> disciplinas,
        BigDecimal valorTotal,
        LocalDateTime dataNotificacao) {

    public static CobrancaResponse de(Cobranca c, String alunoNome, List<String> disciplinas) {
        return new CobrancaResponse(c.getId(), c.getAlunoId(), alunoNome, c.getSemestre(), disciplinas,
                c.getValorTotal(), c.getDataNotificacao());
    }
}
