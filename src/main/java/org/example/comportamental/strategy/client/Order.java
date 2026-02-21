package org.example.comportamental.strategy.client;

import org.example.comportamental.strategy.strategies.IFreteStrategy;

public class Order {
    private double valor;
    private IFreteStrategy strategy;

    public Order(double valor, IFreteStrategy strategy) {
        this.valor = valor;
        this.strategy = strategy;
    }

    public void getFrete(){
        double frete = this.strategy.calculate(valor);
        System.out.println("Frete: " + frete);
    }
}
