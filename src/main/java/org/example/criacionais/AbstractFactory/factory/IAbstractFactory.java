package org.example.criacionais.AbstractFactory.factory;

import org.example.criacionais.AbstractFactory.entities.chair.Chair;
import org.example.criacionais.AbstractFactory.entities.sofa.Sofa;
import org.example.criacionais.AbstractFactory.entities.table.Table;

public interface IAbstractFactory {
    Chair createChair();
    Table createTable();
    Sofa createSofa();
}
