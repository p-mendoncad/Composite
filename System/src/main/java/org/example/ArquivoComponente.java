package org.example;

public abstract class ArquivoComponente {

    private String nome;

    public ArquivoComponente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public abstract String getEstrutura();
}