package com.solid;

interface Payment {
	void pay();
}

class Creditecartpayment implements Payment {
	public void pay() {
		System.out.println(" Its created card payments");
	}
}

class DebitCardPayment implements Payment {
	public void pay() {
		System.out.println("DebitCardPayment Done");
	}
}

class UpiPayment implements Payment {
	public void pay() {
		System.out.println(" UpiPayment Done");
	}
}

public class OCP extends UpiPayment {
	public static void main(String[] args) {
		Payment payment = new UpiPayment();
		payment.pay();
	}
}
