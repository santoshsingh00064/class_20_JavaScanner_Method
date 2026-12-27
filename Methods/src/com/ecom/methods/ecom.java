package com.ecom.methods;

public class ecom {

	int productPrice = 5000;

	public double sendMoney(double discountPercentage) {

		double discountAmount = 0;

		if (discountPercentage > 0 && discountPercentage <= 100) {
			discountAmount = (productPrice * discountPercentage) / 100;

			System.out.println("Product Price:" + productPrice);
			System.out.println("Discount Percentage:" + discountPercentage);
			System.out.println("Discount Amount:" + discountAmount);

			productPrice = (int) (productPrice - discountAmount);
		} else {
			System.out.println("Invalid Discount Percentage");
		}
		System.out.println("Final Product Price:" + productPrice);
		return discountAmount;
	}
}
