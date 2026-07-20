package com.solid;

interface bankpayments {
	void pay();
}

class Creaditedcard implements bankpayments {
	public void pay() {
		System.out.println(" Creadit card payment done");
	}
}

class DebitcardPayment implements bankpayments {

	@Override
	public void pay() {
		System.out.println(" Debit card payments Done !!!");
	}

}

class UPIPayments implements bankpayments {

	@Override
	public void pay() {
		System.out.println(" UPI PAYMENTS DONE !!!!");

	}

}

public class OCPDEMO {

	public static void main(String[] args) {

		bankpayments payment = new UPIPayments();
		payment.pay();

	}

}
