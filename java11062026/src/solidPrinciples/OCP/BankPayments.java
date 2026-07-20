package solidPrinciples.OCP;

interface Payments {
	void pay();
}

class CreatedCart implements Payments {

	public void pay() {
		System.out.println("Created Card Payments ");
	}

}

class DebitCard implements Payments {
	public void pay() {
		System.out.println(" Debit card Paymentys ");
	}
}

class UPIPayments implements Payments {
	public void pay() {
		System.out.println(" UPI PAYMENTS ");
	}
}

public class BankPayments {

	public static void main(String[] args) {
		Payments bankPayments = new UPIPayments();
		bankPayments.pay();

	}

}
