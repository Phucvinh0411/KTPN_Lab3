package it.iuh.fit.Payment.impl.decorator;

import it.iuh.fit.Payment.Payment;

public abstract class PaymentDecorator implements Payment{
	protected Payment payment;
    public PaymentDecorator(Payment payment) { this.payment = payment; }
}
