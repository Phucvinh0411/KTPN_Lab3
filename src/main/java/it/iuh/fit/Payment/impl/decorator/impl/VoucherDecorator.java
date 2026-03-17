package it.iuh.fit.Payment.impl.decorator.impl;

import it.iuh.fit.Payment.Payment;
import it.iuh.fit.Payment.impl.decorator.PaymentDecorator;

public class VoucherDecorator extends PaymentDecorator{

	public VoucherDecorator(Payment payment) {
		super(payment);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double getAmount() {
		return payment.getAmount()- 15000;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return payment.getDescription()+" - Voucher 15k";
	}
	

}
