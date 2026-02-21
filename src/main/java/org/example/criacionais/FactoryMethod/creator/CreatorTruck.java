package org.example.criacionais.FactoryMethod.creator;

import org.example.criacionais.FactoryMethod.entites.ITransport;
import org.example.criacionais.FactoryMethod.entites.Truck;

public class CreatorTruck implements ICreator {

    @Override
    public ITransport createTransport() {
        return new Truck();
    }

    public void render(){
        ITransport truck = createTransport();
        System.out.println(truck.deliver());
    }
}
