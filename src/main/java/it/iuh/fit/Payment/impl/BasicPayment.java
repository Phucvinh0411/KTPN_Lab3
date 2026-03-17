package it.iuh.fit.Payment.impl;

import it.iuh.fit.Payment.Payment;

public class BasicPayment implements Payment{
	
	private double bookPrice;
	

	public BasicPayment(double bookPrice) {
		super();
		this.bookPrice = bookPrice;
	}

	@Override
	public double getAmount() {
		// TODO Auto-generated method stub
		return bookPrice;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return "Thanh toan thanh cong";
	}
	
}
