package com.phonepay.payment;

public class FundTransfer {

	int senderBalance = 1000;
	int receiverBalance = 2000;

	public boolean sendMoney(String pin, int amount, String accountNo) {
		boolean result = false;

		// do the transaction
		if (pin.equals("1234")) // this will be read from database
		{
			System.out.println("Doing fund transfer....");
			senderBalance = senderBalance - amount;
			receiverBalance = receiverBalance + amount;
			result = true;
		} else {
			System.out.println("Invalid pin!");
		}
		System.out.println("sender Balance" + senderBalance);
		System.out.println("receiver Balance" + receiverBalance);
		return result;
	}
}
