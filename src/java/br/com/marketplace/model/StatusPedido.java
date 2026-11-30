/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.marketplace.model;

public enum StatusPedido {
    CRIADO("Criado", "secondary"),
    PAGO("Pago", "info"),
    EM_SEPARACAO("Em separação", "warning"),
    ENVIADO("Enviado", "primary"),
    ENTREGUE("Entregue", "success"),
    CANCELADO("Cancelado", "danger");

    private final String label;
    private final String cor;

    StatusPedido(String label, String cor) {
        this.label = label;
        this.cor = cor;
    }

    public String getLabel() { return label; }
    public String getCor() { return cor; }

    public StatusPedido proximo() {
        switch (this) {
            case CRIADO: return PAGO;
            case PAGO: return EM_SEPARACAO;
            case EM_SEPARACAO: return ENVIADO;
            case ENVIADO: return ENTREGUE;
            default: return null;
        }
    }
}
