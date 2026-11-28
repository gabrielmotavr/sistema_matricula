package br.pucminas.sistemamatricula.security;

import br.pucminas.sistemamatricula.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

/**
 * Gera o token JWT entregue ao usuário após o login.
 * O token guarda o id, o nome, o login e o perfil do usuário e é assinado com a chave secreta
 * do servidor; nas próximas requisições o front-end o envia no cabeçalho Authorization.
 */
@Service
public class TokenService {

    private final JwtEncoder jwtEncoder;
    private final Duration validade;

    public TokenService(JwtEncoder jwtEncoder, @Value("${app.jwt.validade-horas:8}") long validadeHoras) {
        this.jwtEncoder = jwtEncoder;
        this.validade = Duration.ofHours(validadeHoras);
    }

    public String gerarToken(Usuario usuario) {
        Instant agora = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("sistema-matricula")
                .issuedAt(agora)
                .expiresAt(agora.plus(validade))
                .subject(usuario.getId())
                .claim("nome", usuario.getNome())
                .claim("login", usuario.getLogin())
                .claim("perfil", usuario.getPerfil().name())
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }
}
