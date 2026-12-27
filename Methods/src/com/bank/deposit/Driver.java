package com.bank.deposit;

public class Driver {

	public static void main(String[] args) {

		BankAccount account = new BankAccount();

		boolean status = account.depositMoney(2000);
		System.out.println("Transaction Status:" + status);
	}

}
