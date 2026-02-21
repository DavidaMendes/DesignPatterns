package org.example.criacionais.AbstractFactory.entities.chair;

import org.example.criacionais.AbstractFactory.entities.Product;

public class Chair extends Product {
    public Chair(String style) {
        super(style, 1, 1.2);
    }
}
