package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pasta extends ArquivoComponente {

    private List<ArquivoComponente> componentes;

    public Pasta(String nome) {
        super(nome);
        this.componentes = new ArrayList<ArquivoComponente>();
    }

    public void addComponente(ArquivoComponente componente) {
        this.componentes.add(componente);
    }

    @Override
    public String getEstrutura() {
        String saida = "Pasta: " + this.getNome() + "\n";
        for (ArquivoComponente componente : componentes) {
            saida += componente.getEstrutura();
        }
        return saida;
    }
}
