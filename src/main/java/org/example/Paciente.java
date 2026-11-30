package org.example;

public class Paciente {
    private EntidadesExternas historico;

    public void setHistorico(EntidadesExternas historico) {
        this.historico = historico;
    }

    public String getHistorico() {
        if (this.historico == null) {
            throw new NullPointerException("Paciente sem historico");
        }
        return this.historico.getEntidadesExternas();
    }
}