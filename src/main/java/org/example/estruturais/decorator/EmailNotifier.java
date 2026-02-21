package org.example.estruturais.decorator;

import org.example.estruturais.decorator.abstrac.Notifier;

public class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Mandado por Email: " + message);
    }
}
