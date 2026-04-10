package com.example.myapplication;

public class Contatos {
    private int id;
    private String Nome;
    private String Telefone;
    private String Email;
    private String Cidade;
    private String Categoria;
    private boolean favoritos;

    public Contatos(int id, String nome, String telefone, String email, String cidade, String categoria, boolean favoritos) {
        this.id = id;
        Nome = nome;
        Telefone = telefone;
        Email = email;
        Cidade = cidade;
        Categoria = categoria;
        this.favoritos = favoritos;


    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public String getTelefone() {
        return Telefone;
    }

    public void setTelefone(String telefone) {
        Telefone = telefone;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getCidade() {
        return Cidade;
    }

    public void setCidade(String cidade) {
        Cidade = cidade;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String categoria) {
        Categoria = categoria;
    }

    public boolean isFavoritos() {
        return favoritos;
    }

    public void setFavoritos(boolean favoritos) {
        this.favoritos = favoritos;
    }
}
