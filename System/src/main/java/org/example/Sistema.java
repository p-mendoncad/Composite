package org.example;

public class Sistema {

    private ArquivoComponente raiz;

    public void setRaiz(ArquivoComponente raiz) {
        this.raiz = raiz;
    }

    public String getExibicaoSistema() {
        if (this.raiz == null) {
            throw new NullPointerException("Sistema de arquivos vazio");
        }
        return this.raiz.getEstrutura();
    }
}