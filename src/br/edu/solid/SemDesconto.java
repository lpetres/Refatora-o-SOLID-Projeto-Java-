package br.edu.solid;

public class SemDesconto implements EstrategiaDesconto {

    @Override
    public double calcular(double valor) {
        return valor;
    }
}
