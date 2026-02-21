package org.example.comportamental.observer;

public class Customer implements ISubscriber {

    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String productName) {
        if (productName.equals("iPhone 16 Pro Max"))
            System.out.println("📩 " + name + " recebeu notificação: Produto disponível → " + productName);
    }
}

