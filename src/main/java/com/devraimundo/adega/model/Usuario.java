package com.devraimundo.adega.model;

import com.devraimundo.adega.enums.PerfilUsuario;

import java.util.Objects;

public class Usuario {
    private static long contador = 0;
    private Long idUsuario;
    private String nome;
    private String login;
    private String senha;
    private boolean ativo;
    private PerfilUsuario perfil;

    public Usuario() {}

    public Usuario(String nome, String login, String senha, PerfilUsuario perfil) {
        if (nome == null || nome.isEmpty() || login == null || login.isEmpty() || senha == null) {
            throw new IllegalArgumentException("Dados inválidos");
        }
        this.idUsuario = ++contador;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.ativo = true;
        this.perfil = perfil;
    }

    public void mudarSenha(String senha) {
        this.senha = senha;
    }

    public void ativar() {
        this.ativo = true;
    }

    public void desativar() {
        this.ativo = false;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(getIdUsuario(), usuario.getIdUsuario());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdUsuario());
    }

    @Override
    public String toString() {
        return String.format(
                """
                ----------------------------------------
                USUÁRIO #%d - %s
                Login : %s
                Perfil: %s
                Status: %s
                ----------------------------------------""",
                idUsuario,
                nome,
                login,
                perfil,
                (ativo ? "Ativo" : "Inativo")
        );
    }
}
