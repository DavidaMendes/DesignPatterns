package org.example.criacionais.AbstractFactory.factory;

import org.example.criacionais.AbstractFactory.entities.chair.Chair;
import org.example.criacionais.AbstractFactory.entities.chair.ChairModern;
import org.example.criacionais.AbstractFactory.entities.sofa.Sofa;
import org.example.criacionais.AbstractFactory.entities.sofa.SofaModern;
import org.example.criacionais.AbstractFactory.entities.table.Table;
import org.example.criacionais.AbstractFactory.entities.table.TableModern;

public class FactoryModern implements IAbstractFactory{
    @Override
    public Chair createChair() {
        return new ChairModern();
    }

    @Override
    public Table createTable() {
        return new TableModern();
    }

    @Override
    public Sofa createSofa() {
        return new SofaModern();
    }
}
