package org.example.criacionais.AbstractFactory;

import org.example.criacionais.AbstractFactory.entities.chair.Chair;
import org.example.criacionais.AbstractFactory.entities.sofa.Sofa;
import org.example.criacionais.AbstractFactory.entities.table.Table;
import org.example.criacionais.AbstractFactory.factory.IAbstractFactory;

public class Application {
    private Chair chair;
    private Table table;
    private Sofa sofa;

    public Application(IAbstractFactory abstractFactory) {
        chair = abstractFactory.createChair();
        table = abstractFactory.createTable();
        sofa = abstractFactory.createSofa();
    }

    public void renders(){
        System.out.println(chair + "\t" + table + "\t" + sofa);
    }

}
