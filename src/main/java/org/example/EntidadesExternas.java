package org.example;

public abstract class EntidadesExternas {
    private String descricao;

    public EntidadesExternas(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public abstract String getEntidadesExternas();
}