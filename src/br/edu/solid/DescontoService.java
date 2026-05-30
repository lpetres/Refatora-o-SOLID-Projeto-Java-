package br.edu.solid;

public class DescontoService {

    private EstrategiaDesconto estrategia;

    public DescontoService(EstrategiaDesconto estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularValorFinal(double valor) {
        return estrategia.calcular(valor);
    }
}
