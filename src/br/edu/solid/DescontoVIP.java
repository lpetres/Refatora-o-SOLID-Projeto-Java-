package br.edu.solid;

public class DescontoVIP implements EstrategiaDesconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.90;
    }
}
