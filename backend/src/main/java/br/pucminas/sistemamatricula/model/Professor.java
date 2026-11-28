package br.pucminas.sistemamatricula.model;

import br.pucminas.sistemamatricula.model.enums.Perfil;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "professores")
public class Professor extends Usuario {

    private String titulacao;

    public Professor() {
    }

    public Professor(String nome, String login, String senha, String titulacao) {
        super(nome, login, senha);
        this.titulacao = titulacao;
    }

    @Override
    public Perfil getPerfil() {
        return Perfil.PROFESSOR;
    }

    public String getTitulacao() { return titulacao; }
    public void setTitulacao(String titulacao) { this.titulacao = titulacao; }
}
