package br.pucminas.sistemamatricula.controller;

import br.pucminas.sistemamatricula.dto.LoginRequest;
import br.pucminas.sistemamatricula.dto.LoginResponse;
import br.pucminas.sistemamatricula.dto.UsuarioLogado;
import br.pucminas.sistemamatricula.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /** Rota pública: recebe usuário e senha e devolve o token JWT. */
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.autenticar(request.login(), request.senha());
    }

    /** Rota protegida: devolve os dados do usuário dono do token. */
    @GetMapping("/me")
    public UsuarioLogado me(@AuthenticationPrincipal Jwt jwt) {
        return UsuarioLogado.de(jwt);
    }
}
