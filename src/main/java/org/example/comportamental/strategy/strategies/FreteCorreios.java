package org.example.comportamental.strategy.strategies;

public class FreteCorreios implements IFreteStrategy{
    @Override
    public double calculate(double valor) {
        return valor * 0.5;
    }
}
