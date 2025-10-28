package br.backend;

public class Calculadora implements ICalculadora{

    private Double a;
    private Double b;

    public Calculadora() {
    }

    public Calculadora(Double a, Double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double getValorA() {
        return a;
    }

    @Override
    public double getValorB() {
        return b;
    }

    @Override
    public void setValorA(double valorA) {
        this.a = valorA;
    }

    @Override
    public void setValorB(double valorB) {
        this.b = valorB;
    }

    @Override
    public Double somar() {
        return a + b;
    }

    @Override
    public Double subtrair() {
        return a - b;
    }

    @Override
    public Double multiplicar() {
        return a * b;
    }

    @Override
    public Double dividir() {
        return a / b;
    }
}
