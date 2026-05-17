package br.ufpb.streaming.model;

public class Perfil {

    private int idPerfil;
    private String nome;

    public Perfil(int idPerfil, String nome) {
        this.idPerfil = idPerfil;
        this.nome = nome;
    }

    public int getIdPerfil() {
        return idPerfil;
    }

    public String getNome() {
        return nome;
    }
}
