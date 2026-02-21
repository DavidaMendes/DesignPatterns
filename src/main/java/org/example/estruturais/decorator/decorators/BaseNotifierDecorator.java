package org.example.estruturais.decorator.decorators;

import org.example.estruturais.decorator.abstrac.Notifier;

public abstract class BaseNotifierDecorator implements Notifier {

    protected Notifier wrappee;

    public BaseNotifierDecorator(Notifier notifier) {
        this.wrappee = notifier;
    }

    @Override
    public void send(String message) {
        wrappee.send(message);
    }
}
