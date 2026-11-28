package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import br.pucminas.sistemamatricula.service.MatriculaService;
import br.pucminas.sistemamatricula.service.PeriodoMatriculaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Testa a API do aluno: formato do JSON, uso do id do token e mensagens de regra de negócio. */
@SpringBootTest(properties = "app.seed.enabled=false")
@AutoConfigureMockMvc
class AlunoControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private MatriculaService matriculaService;
    @MockitoBean
    private PeriodoMatriculaService periodoService;

    private static JwtRequestPostProcessor aluno() {
        return jwt().jwt(j -> j.subject("aluno-1").claim("perfil", "ALUNO").claim("nome", "Gabriel"))
                .authorities(new SimpleGrantedAuthority("ROLE_ALUNO"));
    }

    @Test
    void periodoAtualRetornaDatasNoFormatoIso() throws Exception {
        PeriodoMatricula periodo = new PeriodoMatricula("2027/1", LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 20));
        when(periodoService.buscarPeriodoAtual()).thenReturn(Optional.of(periodo));
        when(periodoService.estaAbertoHoje(periodo)).thenReturn(true);

        mvc.perform(get("/api/aluno/periodo").with(aluno()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.aberto").value(true))
                .andExpect(jsonPath("$.periodo.semestre").value("2027/1"))
                .andExpect(jsonPath("$.periodo.dataInicio").value("2027-01-10"));
    }

    @Test
    void matriculaUsaOIdDoAlunoDoTokenERetorna201() throws Exception {
        when(matriculaService.matricular(eq("aluno-1"), eq("disc-1"), eq(TipoMatricula.OPTATIVA)))
                .thenReturn(new Matricula("aluno-1", "disc-1", "2027/1", TipoMatricula.OPTATIVA));

        mvc.perform(post("/api/aluno/matriculas").with(aluno())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"disciplinaId\":\"disc-1\",\"tipo\":\"OPTATIVA\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.alunoId").value("aluno-1"))
                .andExpect(jsonPath("$.tipo").value("OPTATIVA"))
                .andExpect(jsonPath("$.status").value("ATIVA"));
    }

    @Test
    void matriculaForaDoPeriodoRetornaMensagemDeErro() throws Exception {
        when(matriculaService.matricular(any(), any(), any()))
                .thenThrow(new RegraNegocioException("Não há período de matrículas aberto no momento"));

        mvc.perform(post("/api/aluno/matriculas").with(aluno())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"disciplinaId\":\"disc-1\",\"tipo\":\"OBRIGATORIA\"}"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.erro").value("Não há período de matrículas aberto no momento"));
    }

    @Test
    void tipoDeMatriculaInvalidoRetorna400() throws Exception {
        mvc.perform(post("/api/aluno/matriculas").with(aluno())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"disciplinaId\":\"disc-1\",\"tipo\":\"QUALQUER\"}"))
                .andExpect(status().isBadRequest());
    }
}
