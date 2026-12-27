package com.electricity.payment;

public class Driver {

	public static void main(String[] args) {

		ElectricityBill bill = new ElectricityBill();
		boolean status = bill.payBill("123456789", 1500);

		System.out.println("Payment Status:" + status);
	}

}
