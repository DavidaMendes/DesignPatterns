package org.example.estruturais.facade;

import org.example.estruturais.facade.facade.PaymentFacade;

public class Run {
    public static void main(String[] args) {

        PaymentFacade paymentFacade = new PaymentFacade();

        paymentFacade.pay();
    }
}
