package com.mobile.recharge;

public class MobileRecharge {

	int walletBalance = 1000;

	public boolean recharge(String mobileNo, int amount) {

		boolean result = false;

		if (mobileNo.length() == 10) {

			if (amount > 0 && walletBalance >= amount) {

				System.out.println("Recharge successful");

				walletBalance = walletBalance - amount;

				result = true;

			} else {

				System.out.println("Insufficient balance or invalid amount");
			}

		} else {

			System.out.println("Invalid mobile number");
		}

		System.out.println("Wallet Balance: " + walletBalance);

		return result;
	}
}