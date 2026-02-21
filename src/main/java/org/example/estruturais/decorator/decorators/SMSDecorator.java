package org.example.estruturais.decorator.decorators;

import org.example.estruturais.decorator.abstrac.Notifier;

public class SMSDecorator extends BaseNotifierDecorator {

    public SMSDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Mandado por SMS: " + message);
    }
}
