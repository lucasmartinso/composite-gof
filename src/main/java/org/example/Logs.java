package org.example;

import java.util.ArrayList;
import java.util.List;

public class Logs extends EntidadesExternas {
    private List<EntidadesExternas> entidades;

    public Logs(String descricao) {
        super(descricao);
        this.entidades = new ArrayList<>();
    }

    public void addEntidade(EntidadesExternas entidade) {
        this.entidades.add(entidade);
    }

    public String getEntidadesExternas() {
        String saida = "Logs: " + this.getDescricao() + "\n";
        for (EntidadesExternas entidade : entidades) {
            saida += entidade.getEntidadesExternas();
        }
        return saida;
    }
}