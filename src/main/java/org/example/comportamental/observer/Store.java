package org.example.comportamental.observer;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<ISubscriber> subscribers = new ArrayList<>();
    private String newProduct;

    public void subscribe(ISubscriber s) {
        subscribers.add(s);
        System.out.println("Cliente registrado para notificações.");
    }

    public void unsubscribe(ISubscriber s) {
        subscribers.remove(s);
        System.out.println("Cliente removido das notificações.");
    }

    public void notifySubscribers() {
        for (ISubscriber s : subscribers) {
            s.update(newProduct);
        }
    }

    public void addNewProduct(String productName) {
        this.newProduct = productName;
        System.out.println("\n🚀 Loja recebeu novo produto: " + productName);
        notifySubscribers();
    }
}

