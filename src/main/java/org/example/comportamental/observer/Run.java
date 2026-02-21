package org.example.comportamental.observer;

import java.util.ArrayList;
import java.util.List;

public class Run {
    public static void main(String[] args) {
        Store store = new Store();

        ISubscriber cliente1 = new Customer("Davi");
        ISubscriber cliente2 = new Customer("Maria");

        store.subscribe(cliente1);
        store.subscribe(cliente2);

        String[] produtos = {"Xiaomi","Samsung S26", "iPhone 16 Pro Max", "iPhone 12 Pro Max"};

        for(String produto : produtos){
            store.addNewProduct(produto);
        }
    }
}
