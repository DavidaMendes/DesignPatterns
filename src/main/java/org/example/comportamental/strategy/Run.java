package org.example.comportamental.strategy;

import org.example.comportamental.strategy.client.Order;
import org.example.comportamental.strategy.strategies.FreteCorreios;
import org.example.comportamental.strategy.strategies.FreteSedex;
import org.example.comportamental.strategy.strategies.IFreteStrategy;

public class Run {
    public static void main(String[] args) {
        IFreteStrategy[] strategies =  new IFreteStrategy[]{
                new FreteCorreios(),
                new FreteSedex()
        };

        for (IFreteStrategy strategy : strategies){
            Order order = new Order(100, strategy);
            order.getFrete();
        }
    }
}
