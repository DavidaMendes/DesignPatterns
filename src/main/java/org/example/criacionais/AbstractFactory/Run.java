package org.example.criacionais.AbstractFactory;

import org.example.criacionais.AbstractFactory.factory.FactoryDeco;
import org.example.criacionais.AbstractFactory.factory.FactoryModern;
import org.example.criacionais.AbstractFactory.factory.IAbstractFactory;

import java.util.Scanner;

public class Run {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Application app;
        IAbstractFactory abstractFactory;

        System.out.println("What type for furniture ?");
        int type = sc.nextInt();
        if (type == 1)
        {
            abstractFactory = new FactoryDeco();
        } else {
            abstractFactory = new FactoryModern();
        }

        app = new Application(abstractFactory);
        app.renders();
        sc.close();
    }
}
