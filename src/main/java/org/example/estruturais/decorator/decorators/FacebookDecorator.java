package org.example.estruturais.decorator.decorators;

import org.example.estruturais.decorator.abstrac.Notifier;

public class FacebookDecorator extends BaseNotifierDecorator {

    public FacebookDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Mandado por Facebook: " + message);
    }
}
