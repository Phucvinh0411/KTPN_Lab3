package it.iuh.fit.Payment.impl.decorator.impl;

import it.iuh.fit.Payment.Payment;
import it.iuh.fit.Payment.impl.decorator.PaymentDecorator;

public class ShippingFeeDecorator extends PaymentDecorator{

	public ShippingFeeDecorator(Payment payment) {
		super(payment);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double getAmount() {
		// TODO Auto-generated method stub
		return payment.getAmount()+ 30000;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return payment.getDescription()+" + Phi van chuyen";
	}

}
