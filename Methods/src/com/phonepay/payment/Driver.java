package com.phonepay.payment;

public class Driver {

	public static void main(String[] args) {

		FundTransfer fundTransfer = new FundTransfer();

		System.out.println("Sender Balance(Before Txn)" + fundTransfer.senderBalance);
		System.out.println("Receiver Balance(Before Txn)" + fundTransfer.receiverBalance);

		boolean status = fundTransfer.sendMoney("1234", 100, "746464677859"); // calling the method ----> using the
																				// method

		System.out.println("Status to transaction is :" + fundTransfer);

		System.out.println("Sender Balance(After Txn)" + fundTransfer.senderBalance);
		System.out.println("Receiver Balance(After Txn)" + fundTransfer.receiverBalance);
	}

}
