package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.model.enums.Perfil;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Superclasse de todos os usuários do sistema (Aluno, Professor e Secretaria).
 * RN01: todo usuário tem login e senha, usados para validar o acesso.
 */
public abstract class Usuario {

    @Id
    private String id;
    private String nome;
    @Indexed(unique = true)
    private String login;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String senha;

    protected Usuario() {
    }

    protected Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    /** Cada subclasse informa o seu perfil de acesso. */
    public abstract Perfil getPerfil();

    /**
     * Verifica se a senha informada no login confere com a senha do usuário.
     * A senha é armazenada criptografada (hash BCrypt), por isso a comparação
     * é feita pelo PasswordEncoder e não com equals.
     */
    public boolean validarSenha(String senhaInformada, PasswordEncoder encoder) {
        if (senhaInformada == null || senha == null) {
            return false;
        }
        return encoder.matches(senhaInformada, senha);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}
