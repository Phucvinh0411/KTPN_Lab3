package it.iuh.fit.Tax.impl;

import it.iuh.fit.Tax.TaxStrategy;

public class TextbookTax implements TaxStrategy {

	@Override
	public double calculateTax(double price) {
		// TODO Auto-generated method stub
		return price * 0.05;
	}
	
}
