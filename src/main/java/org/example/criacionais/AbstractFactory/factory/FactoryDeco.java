package org.example.criacionais.AbstractFactory.factory;

import org.example.criacionais.AbstractFactory.entities.chair.Chair;
import org.example.criacionais.AbstractFactory.entities.chair.ChairDeco;
import org.example.criacionais.AbstractFactory.entities.sofa.Sofa;
import org.example.criacionais.AbstractFactory.entities.sofa.SofaDeco;
import org.example.criacionais.AbstractFactory.entities.table.Table;
import org.example.criacionais.AbstractFactory.entities.table.TableDeco;

public class FactoryDeco implements IAbstractFactory{
    @Override
    public Chair createChair() {
        return new ChairDeco();
    }

    @Override
    public Table createTable() {
        return new TableDeco();
    }

    @Override
    public Sofa createSofa() {
        return new SofaDeco();
    }
}
