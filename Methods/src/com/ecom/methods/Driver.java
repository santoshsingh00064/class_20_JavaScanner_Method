package com.ecom.methods;

public class Driver {

	public static void main(String[] args) {

		ecom product = new ecom();
		double discount = product.sendMoney(20);

		System.out.println("Total Discount:" + discount);

	}

}
