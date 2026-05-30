package br.edu.solid;

public class Pedido {

    private String cliente;
    private double valor;
    private String tipoCliente;

    public Pedido(String cliente, double valor, String tipoCliente) {
        this.cliente = cliente;
        this.valor = valor;
        this.tipoCliente = tipoCliente;
    }

    public String getCliente() {
        return cliente;
    }

    public double getValor() {
        return valor;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }
}
