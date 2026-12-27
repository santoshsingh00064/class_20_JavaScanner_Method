package com.atm.withdrawl;

public class Driver {

	public static void main(String[] args) {

		ATMwithdrawl atm = new ATMwithdrawl();
		boolean status = atm.withdrawMoney("1234", 3000);

		System.out.println("Transaction Status:" + status);
	}

}
