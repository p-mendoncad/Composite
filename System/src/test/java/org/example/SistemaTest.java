package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class SistemaTest {

    @Test
    void deveRetornarEstruturaSistema() {
        Pasta pasta1 = new Pasta("Imagens");

        Pasta pasta2 = new Pasta("Documentos");
        Arquivo arquivo21 = new Arquivo("tcc.docx", 500);
        pasta2.addComponente(arquivo21);

        Pasta pasta3 = new Pasta("Musicas");
        Arquivo arquivo31 = new Arquivo("musica1.mp3", 4000);
        Arquivo arquivo32 = new Arquivo("musica2.mp3", 3500);
        pasta3.addComponente(arquivo31);
        pasta3.addComponente(arquivo32);

        Pasta raiz = new Pasta("Disco C:");
        raiz.addComponente(pasta1);
        raiz.addComponente(pasta2);
        raiz.addComponente(pasta3);

        Sistema sistema = new Sistema();
        sistema.setRaiz(raiz);

        assertEquals("Pasta: Disco C:\n" +
                "Pasta: Imagens\n" +
                "Pasta: Documentos\n" +
                "Arquivo: tcc.docx - Tamanho: 500KB\n" +
                "Pasta: Musicas\n" +
                "Arquivo: musica1.mp3 - Tamanho: 4000KB\n" +
                "Arquivo: musica2.mp3 - Tamanho: 3500KB\n", sistema.getExibicaoSistema());
    }

    @Test
    void deveRetornarExcecaoSistemaSemRaiz() {
        try {
            Sistema sistema = new Sistema();
            sistema.getExibicaoSistema();
            fail();
        }
        catch(NullPointerException e){
                assertEquals("Sistema de arquivos vazio", e.getMessage());
        }
    }
}