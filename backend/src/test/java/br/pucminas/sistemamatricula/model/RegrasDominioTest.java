package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.enums.StatusDisciplina;
import br.pucminas.sistemamatricula.model.enums.StatusMatricula;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testes das regras de negócio implementadas nas entidades. */
class RegrasDominioTest {

    private List<Matricula> matriculas(TipoMatricula tipo, int quantidade) {
        return new ArrayList<>(IntStream.range(0, quantidade)
                .mapToObj(i -> new Matricula("aluno", "disc" + i, "2027/1", tipo))
                .toList());
    }

    // ---------- RN03: 4 obrigatórias + 2 optativas ----------

    @Test
    void alunoPodeTerAte4Obrigatorias() {
        Aluno aluno = new Aluno();
        assertTrue(aluno.podeMatricular(TipoMatricula.OBRIGATORIA, matriculas(TipoMatricula.OBRIGATORIA, 3)));
        assertFalse(aluno.podeMatricular(TipoMatricula.OBRIGATORIA, matriculas(TipoMatricula.OBRIGATORIA, 4)));
    }

    @Test
    void alunoPodeTerAte2Optativas() {
        Aluno aluno = new Aluno();
        assertTrue(aluno.podeMatricular(TipoMatricula.OPTATIVA, matriculas(TipoMatricula.OPTATIVA, 1)));
        assertFalse(aluno.podeMatricular(TipoMatricula.OPTATIVA, matriculas(TipoMatricula.OPTATIVA, 2)));
    }

    @Test
    void limitesDeObrigatoriasEOptativasSaoIndependentes() {
        Aluno aluno = new Aluno();
        List<Matricula> quatroObrigatorias = matriculas(TipoMatricula.OBRIGATORIA, 4);
        assertTrue(aluno.podeMatricular(TipoMatricula.OPTATIVA, quatroObrigatorias));
    }

    @Test
    void matriculasCanceladasNaoContamNoLimite() {
        Aluno aluno = new Aluno();
        List<Matricula> lista = matriculas(TipoMatricula.OBRIGATORIA, 4);
        lista.getFirst().cancelar();
        assertTrue(aluno.podeMatricular(TipoMatricula.OBRIGATORIA, lista));
    }

    // ---------- RN05 e RN06: máximo de 60 e mínimo de 3 alunos ----------

    @Test
    void inscricoesEncerramAoAtingir60Alunos() {
        Disciplina disciplina = new Disciplina();
        assertTrue(disciplina.inscricoesAbertas(59));
        assertFalse(disciplina.inscricoesAbertas(60));
        assertEquals(1, disciplina.vagasRestantes(59));
        assertEquals(0, disciplina.vagasRestantes(60));
    }

    @Test
    void disciplinaForaDoPeriodoDeMatriculaNaoRecebeInscricoes() {
        Disciplina disciplina = new Disciplina();
        disciplina.setStatus(StatusDisciplina.ATIVA);
        assertFalse(disciplina.inscricoesAbertas(0));
    }

    @Test
    void disciplinaComPeloMenos3AlunosFicaAtiva() {
        Disciplina disciplina = new Disciplina();
        assertEquals(StatusDisciplina.ATIVA, disciplina.definirSituacaoFinal(3));
        assertEquals(StatusDisciplina.ATIVA, disciplina.getStatus());
    }

    @Test
    void disciplinaComMenosDe3AlunosECancelada() {
        Disciplina disciplina = new Disciplina();
        assertEquals(StatusDisciplina.CANCELADA, disciplina.definirSituacaoFinal(2));
        assertEquals(StatusDisciplina.CANCELADA, new Disciplina().definirSituacaoFinal(0));
    }

    // ---------- RN04: período de matrículas ----------

    @Test
    void periodoAbertoSomenteEntreAsDatasEEnquantoNaoEncerrado() {
        PeriodoMatricula periodo = new PeriodoMatricula("2027/1", LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 20));
        assertFalse(periodo.estaAberto(LocalDate.of(2027, 1, 9)));
        assertTrue(periodo.estaAberto(LocalDate.of(2027, 1, 10)));
        assertTrue(periodo.estaAberto(LocalDate.of(2027, 1, 20)));
        assertFalse(periodo.estaAberto(LocalDate.of(2027, 1, 21)));

        periodo.encerrar();
        assertFalse(periodo.estaAberto(LocalDate.of(2027, 1, 15)));
        assertThrows(RegraNegocioException.class, periodo::encerrar);
    }

    // ---------- Matrícula, currículo, curso e cobrança ----------

    @Test
    void matriculaPodeSerCanceladaUmaVez() {
        Matricula matricula = new Matricula("a", "d", "2027/1", TipoMatricula.OBRIGATORIA);
        assertTrue(matricula.estaAtiva());
        matricula.cancelar();
        assertEquals(StatusMatricula.CANCELADA, matricula.getStatus());
        assertThrows(RegraNegocioException.class, matricula::cancelar);
    }

    @Test
    void curriculoInformaSeContemDisciplina() {
        Curriculo curriculo = new Curriculo("2027/1", List.of("d1", "d2"));
        assertTrue(curriculo.contemDisciplina("d1"));
        assertFalse(curriculo.contemDisciplina("d3"));
    }

    @Test
    void cursoNaoDuplicaDisciplinas() {
        Curso curso = new Curso("ES", 200);
        curso.adicionarDisciplina("d1");
        curso.adicionarDisciplina("d1");
        assertEquals(List.of("d1"), curso.getDisciplinaIds());
        curso.removerDisciplina("d1");
        assertTrue(curso.getDisciplinaIds().isEmpty());
    }

    @Test
    void cobrancaSomaOValorDasDisciplinas() {
        Disciplina d1 = new Disciplina("A", "A", 4, new BigDecimal("600.00"), "c", "p");
        d1.setId("d1");
        Disciplina d2 = new Disciplina("B", "B", 2, new BigDecimal("400.50"), "c", "p");
        d2.setId("d2");
        Cobranca cobranca = new Cobranca("aluno", "2027/1");
        cobranca.calcularValorTotal(List.of(d1, d2));
        assertEquals(new BigDecimal("1000.50"), cobranca.getValorTotal());
        assertEquals(List.of("d1", "d2"), cobranca.getDisciplinaIds());
    }
}
