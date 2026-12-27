package com.electricity.payment;

public class ElectricityBill {

	int walletBalance = 3000;

	public boolean payBill(String consumerId, int billAmount) {
		boolean result = false;

		if (consumerId != null && !consumerId.isEmpty()) {
			if (billAmount > 0 && walletBalance >= billAmount) {
				System.out.println("Electricity bill paid successfully");

				walletBalance = walletBalance - billAmount;
				result = true;
			} else {
				System.out.println("Insufficient balance or inavlid amount");
			}
		} else {
			System.out.println("Invalid Consumer ID");
		}
		System.out.println("Wallet Balance:" + walletBalance);
		return result;
	}
}
