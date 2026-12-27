package com.mobile.recharge;

public class Driver {

	public static void main(String[] args) {

		MobileRecharge mobile = new MobileRecharge();
		boolean status = mobile.recharge("98976548484", 299);

		System.out.println("Recharge Status:" + status);
	}

}
