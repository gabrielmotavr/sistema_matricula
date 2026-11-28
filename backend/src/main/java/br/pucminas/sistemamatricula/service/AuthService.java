package br.pucminas.sistemamatricula.service;

import br.pucminas.sistemamatricula.dto.LoginResponse;
import br.pucminas.sistemamatricula.dto.UsuarioLogado;
import br.pucminas.sistemamatricula.exception.CredenciaisInvalidasException;
import br.pucminas.sistemamatricula.model.Usuario;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.ProfessorRepository;
import br.pucminas.sistemamatricula.repository.SecretariaRepository;
import br.pucminas.sistemamatricula.security.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/** UC01 - Realizar Login (RN01). */
@Service
public class AuthService {

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final SecretariaRepository secretariaRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(AlunoRepository alunoRepository,
                       ProfessorRepository professorRepository,
                       SecretariaRepository secretariaRepository,
                       PasswordEncoder passwordEncoder,
                       TokenService tokenService) {
        this.alunoRepository = alunoRepository;
        this.professorRepository = professorRepository;
        this.secretariaRepository = secretariaRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    /**
     * Procura o usuário pelo login (em alunos, professores e secretaria), valida a senha
     * e, se estiver correta, devolve um token JWT.
     * A mesma mensagem de erro é usada para usuário inexistente e senha errada,
     * para não revelar quais logins existem.
     */
    public LoginResponse autenticar(String login, String senha) {
        Usuario usuario = buscarPorLogin(login)
                .filter(u -> u.validarSenha(senha, passwordEncoder))
                .orElseThrow(CredenciaisInvalidasException::new);
        return new LoginResponse(tokenService.gerarToken(usuario), UsuarioLogado.de(usuario));
    }

    /** Busca um usuário de qualquer perfil pelo login. */
    public Optional<Usuario> buscarPorLogin(String login) {
        return alunoRepository.findByLogin(login).<Usuario>map(u -> u)
                .or(() -> professorRepository.findByLogin(login))
                .or(() -> secretariaRepository.findByLogin(login));
    }

    /** Usado nos cadastros: o login precisa ser único entre todos os perfis. */
    public boolean loginEmUso(String login) {
        return buscarPorLogin(login).isPresent();
    }
}
