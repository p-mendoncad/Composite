package org.example;

public class Arquivo extends ArquivoComponente {

    private int tamanhoKB;

    public Arquivo(String nome, int tamanhoKB) {
        super(nome);
        this.tamanhoKB = tamanhoKB;
    }

    public int getTamanhoKB() {
        return tamanhoKB;
    }

    public void setTamanhoKB(int tamanhoKB) {
        this.tamanhoKB = tamanhoKB;
    }

    @Override
    public String getEstrutura() {
        return "Arquivo: " + this.getNome() + " - Tamanho: " + this.tamanhoKB + "KB\n";
    }
}
