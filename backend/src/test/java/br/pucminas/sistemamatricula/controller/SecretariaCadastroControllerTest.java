package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.exception.RegraNegocioException;
import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.service.CadastroUsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Testa a API de cadastros da secretaria: perfis, serialização sem senha e tratamento de erros. */
@SpringBootTest(properties = "app.seed.enabled=false")
@AutoConfigureMockMvc
class SecretariaCadastroControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private CadastroUsuarioService cadastroUsuarioService;

    /** Simula um usuário autenticado (token JWT) com o perfil informado. */
    private static JwtRequestPostProcessor comPerfil(String perfil) {
        return jwt().jwt(j -> j.subject("u1").claim("perfil", perfil))
                .authorities(new SimpleGrantedAuthority("ROLE_" + perfil));
    }

    @Test
    void listaAlunosSemExporASenha() throws Exception {
        Aluno aluno = new Aluno("Ana", "ana", "$2a$10$hashDaSenha", "2026002", "curso");
        aluno.setId("a1");
        when(cadastroUsuarioService.listarAlunos()).thenReturn(List.of(aluno));

        mvc.perform(get("/api/secretaria/alunos").with(comPerfil("SECRETARIA")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Ana"))
                .andExpect(jsonPath("$[0].matricula").value("2026002"))
                .andExpect(jsonPath("$[0].senha").doesNotExist());
    }

    @Test
    void professorNaoAcessaCadastrosDaSecretaria() throws Exception {
        mvc.perform(get("/api/secretaria/alunos").with(comPerfil("PROFESSOR")))
                .andExpect(status().isForbidden());
    }

    @Test
    void regraDeNegocioVioladaRetorna422ComMensagem() throws Exception {
        when(cadastroUsuarioService.criarAluno(any())).thenThrow(new RegraNegocioException("O login ana já está em uso"));

        mvc.perform(post("/api/secretaria/alunos").with(comPerfil("SECRETARIA"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Ana\",\"login\":\"ana\",\"senha\":\"123456\",\"matricula\":\"1\",\"cursoId\":\"c\"}"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.erro").value("O login ana já está em uso"));
    }

    @Test
    void camposObrigatoriosSaoValidados() throws Exception {
        mvc.perform(post("/api/secretaria/alunos").with(comPerfil("SECRETARIA"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"\",\"login\":\"ana\",\"matricula\":\"1\",\"cursoId\":\"c\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").value("Informe o nome"));
    }
}
