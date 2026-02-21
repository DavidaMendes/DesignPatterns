package org.example.criacionais.AbstractFactory.entities.table;

import org.example.criacionais.AbstractFactory.entities.Product;

public class Table extends Product {
    public Table(String style) {
        super(style, 1.5, 1.5);
    }
}
