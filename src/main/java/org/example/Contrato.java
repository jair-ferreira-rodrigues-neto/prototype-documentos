package org.example;

public class Contrato implements Cloneable {
    private String clausulasBase;
    private String nomeCliente;

    public Contrato(String clausulasBase) {
        this.clausulasBase = clausulasBase;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getResumo() {
        return clausulasBase + " Assinado por: " + nomeCliente;
    }

    @Override
    public Contrato clone() {
        try {
            return (Contrato) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}