package OPEN.CLOSE.PRINCIPLES.com;

abstract class OCP {

	public static void main(String[] args) {

	}

	interface paymentMethod {
		void pay();
	}

	class creaditCardpayments implements paymentMethod {
		public void pay() {

			System.out.println("Proccing created card Payments");
		}
	}

	class UPIpayment implements paymentMethod {
		public void pay() {
			System.out.println("Proccing UPI Payments ");
		}
	}

	class PaymentService {
		public void processPayment(paymentMethod method) {
			method.pay();
		}
	}

}
