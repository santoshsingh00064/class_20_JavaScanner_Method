package com.bank.deposit;

public class BankAccount {

	int balance = 5000;

	public boolean depositMoney(int amount) {
		boolean result = false;

		if (amount > 0) {
			System.out.println("Money deposited successfully");
			balance = balance + amount;
			result = true;
		} else {
			System.out.println("Inavlid amount");
		}
		System.out.println("Available Balance:" + balance);
		return result;
	}
}
