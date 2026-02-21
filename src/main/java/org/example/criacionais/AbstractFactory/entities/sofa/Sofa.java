package org.example.criacionais.AbstractFactory.entities.sofa;

import org.example.criacionais.AbstractFactory.entities.Product;

public class Sofa extends Product {
    public Sofa(String style) {
        super(style, 2, 1.5);
    }
}
