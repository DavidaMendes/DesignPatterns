package org.example.estruturais.decorator;

import org.example.estruturais.decorator.abstrac.Notifier;
import org.example.estruturais.decorator.decorators.FacebookDecorator;
import org.example.estruturais.decorator.decorators.SMSDecorator;
import org.example.estruturais.decorator.decorators.SlackDecorator;

public class Run {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();

        notifier =
                new SMSDecorator(
                        new FacebookDecorator(
                                new SlackDecorator(notifier)
                        )
                );

        notifier.send("Notificação importante");
    }
}
