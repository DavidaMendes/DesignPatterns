package org.example.criacionais.FactoryMethod.entites;

public class Truck implements ITransport {

    @Override
    public String deliver() {
        return "Truck deliver";
    }
}
