package single_Responsibilities.com;

public class PaymentServices {

	public void processpayment(Oder order) {

		System.out.println("Payment processed for amount: " + order.getAmount());
	}
}
