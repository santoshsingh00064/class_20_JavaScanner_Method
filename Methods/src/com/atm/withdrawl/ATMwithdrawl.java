package com.atm.withdrawl;

public class ATMwithdrawl {

	int balance = 10000;

	public boolean withdrawMoney(String pin, int amount) {
		boolean result = false;

		if (pin.equals("1234")) {
			if (amount > 0 && balance >= amount) {
				System.out.println("Withdrawl successfully");
				balance = balance - amount;
				result = true;
			} else {
				System.out.println("Insufficient balance or invalid amount");
			}
		} else {
			System.out.println("Invalid PIN");
		}
		System.out.println("Available Balance:" + balance);
		return result;
	}
}
