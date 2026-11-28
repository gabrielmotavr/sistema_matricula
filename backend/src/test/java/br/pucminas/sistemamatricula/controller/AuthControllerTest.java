package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.ProfessorRepository;
import br.pucminas.sistemamatricula.repository.SecretariaRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Testa o fluxo de login (UC01) e o controle de acesso por perfil, sem precisar do MongoDB. */
@SpringBootTest(properties = "app.seed.enabled=false")
@AutoConfigureMockMvc
class AuthControllerTest {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private PasswordEncoder encoder;

    @MockitoBean
    private AlunoRepository alunoRepository;
    @MockitoBean
    private ProfessorRepository professorRepository;
    @MockitoBean
    private SecretariaRepository secretariaRepository;

    @BeforeEach
    void setUp() {
        Aluno aluno = new Aluno("Gabriel Mota", "gabriel", encoder.encode("aluno123"), "2026001", null);
        aluno.setId("aluno-1");
        when(alunoRepository.findByLogin(anyString())).thenReturn(Optional.empty());
        when(alunoRepository.findByLogin("gabriel")).thenReturn(Optional.of(aluno));
        when(professorRepository.findByLogin(anyString())).thenReturn(Optional.empty());
        when(secretariaRepository.findByLogin(anyString())).thenReturn(Optional.empty());
    }

    private String login(String login, String senha) {
        return "{\"login\":\"" + login + "\",\"senha\":\"" + senha + "\"}";
    }

    @Test
    void loginComSenhaCorretaRetornaTokenEUsuarioSemSenha() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(login("gabriel", "aluno123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.usuario.nome").value("Gabriel Mota"))
                .andExpect(jsonPath("$.usuario.perfil").value("ALUNO"))
                .andExpect(jsonPath("$.usuario.senha").doesNotExist());
    }

    @Test
    void loginComSenhaErradaRetorna401() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(login("gabriel", "errada")))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.erro").value("Usuário ou senha inválidos"));
    }

    @Test
    void loginComUsuarioInexistenteRetorna401() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(login("ninguem", "x")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void loginSemSenhaRetorna400() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(login("gabriel", "")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").value("Informe a senha"));
    }

    @Test
    void rotaProtegidaSemTokenRetorna401() throws Exception {
        mvc.perform(get("/api/auth/me")).andExpect(status().isUnauthorized());
    }

    @Test
    void tokenValidoDaAcessoAosDadosDoUsuario() throws Exception {
        String token = obterToken();
        mvc.perform(get("/api/auth/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("aluno-1"))
                .andExpect(jsonPath("$.perfil").value("ALUNO"));
    }

    @Test
    void alunoNaoAcessaRotasDaSecretaria() throws Exception {
        String token = obterToken();
        mvc.perform(get("/api/secretaria/cursos").header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    private String obterToken() throws Exception {
        String resposta = mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(login("gabriel", "aluno123")))
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(resposta, "$.token");
    }
}
