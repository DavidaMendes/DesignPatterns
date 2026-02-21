package org.example.criacionais.FactoryMethod.creator;

import org.example.criacionais.FactoryMethod.entites.ITransport;

public interface ICreator {
    public ITransport createTransport();
}
