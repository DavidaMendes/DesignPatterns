package org.example.criacionais.AbstractFactory.entities;

public class Product {
    protected String style;
    protected double width;
    protected double length;

    public Product(String style, double width, double length) {
        this.style = style;
        this.width = width;
        this.length = length;
    }

    @Override
    public String toString() {
        return "Chair{" +
                "style='" + style + '\'' +
                ", width=" + width +
                ", length=" + length +
                '}';
    }

    public String getStyle() {
        return style;
    }

    public double getWidth() {
        return width;
    }

    public double getLength() {
        return length;
    }
}
