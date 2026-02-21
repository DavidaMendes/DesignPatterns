package org.example.criacionais.FactoryMethod.entites;

public class Ship implements ITransport{

    @Override
    public String deliver() {
        return "Ship deliver";
    }
}
