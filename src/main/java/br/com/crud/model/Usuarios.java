package br.com.crud.model;

public class Usuarios {
    private int id;
    private String nome;


    public Usuarios() {}

    public Usuarios(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Usuarios(String nome) {
        this.nome = nome;
    }


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Usuario: " + id + ", Nome: " + nome;
    }
}
