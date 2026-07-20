package com.principles;

interface paymentmethod {
	void pay();
}

class cardpayment implements paymentmethod {
	public void pay() {
		System.out.println("Paid using card");
	}
}

class UPIpayment implements paymentmethod {
	public void pay() {
		System.out.println("Paid using UPI");
	}
}

class PaymentServive {
	public void processPayment(paymentmethod paymentmethod) {
		paymentmethod.pay();
	}
}

public class OCP {
	public static void main(String[] args) {
		PaymentServive paymentServive = new PaymentServive();
		cardpayment cardpayment = new cardpayment();
		UPIpayment ipayment = new UPIpayment();

		paymentServive.processPayment(cardpayment);
		paymentServive.processPayment(ipayment);

	}
}
