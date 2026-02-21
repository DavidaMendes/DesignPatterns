package org.example.criacionais.FactoryMethod.creator;

import org.example.criacionais.FactoryMethod.entites.ITransport;
import org.example.criacionais.FactoryMethod.entites.Ship;

public class CreatorShip implements ICreator{

    @Override
    public ITransport createTransport() {
        return new Ship();
    }

    public void render(){
        ITransport ship = createTransport();
        System.out.println(ship.deliver());
    }
}
