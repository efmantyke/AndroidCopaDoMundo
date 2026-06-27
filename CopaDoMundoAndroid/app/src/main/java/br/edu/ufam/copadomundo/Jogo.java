package br.edu.ufam.copadomundo;

public class Jogo {
    private int id;
    private String nome;
    private int idEstadio;
    private String data;

    public Jogo() {
    }

    public Jogo(int id, String nome, int idEstadio, String data) {
        this.id = id;
        this.nome = nome;
        this.idEstadio = idEstadio;
        this.data = data;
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

    public int getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(int idEstadio) {
        this.idEstadio = idEstadio;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
