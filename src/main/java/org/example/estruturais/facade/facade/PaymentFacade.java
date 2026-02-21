package org.example.estruturais.facade.facade;

import org.example.estruturais.facade.services.*;

public class PaymentFacade {
    private final PaymentValidator validator;
    private final BalanceService balanceService;
    private final PaymentGateway gateway;
    private final TransactionLogger logger;
    private final ReceiptService receiptService;

    public PaymentFacade() {
        this.validator = new PaymentValidator();
        this.balanceService = new BalanceService();
        this.gateway = new PaymentGateway();
        this.logger = new TransactionLogger();
        this.receiptService = new ReceiptService();
    }

    public void pay() {
        validator.isValid();
        balanceService.reserve();
        gateway.pay();
        logger.log();
        receiptService.send();
    }
}
