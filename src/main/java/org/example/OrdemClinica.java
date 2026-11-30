package org.example;

public class OrdemClinica extends EntidadesExternas {
    private String responsavel;

    public OrdemClinica(String descricao, String responsavel) {
        super(descricao);
        this.responsavel = responsavel;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getEntidadesExternas() {
        return "Ordem clinica: " + this.getDescricao() + " - responsavel: " + this.responsavel + "\n";
    }
}