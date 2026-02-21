package org.example.criacionais.FactoryMethod;

import org.example.criacionais.FactoryMethod.creator.CreatorShip;
import org.example.criacionais.FactoryMethod.creator.CreatorTruck;

public class Run {
    public static void main(String[] args) {
        CreatorTruck fac = new CreatorTruck();
        fac.render();

        CreatorShip fac2 = new CreatorShip();
        fac2.render();
    }
}
