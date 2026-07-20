package single_Responsibilities.com;

public class SRP {

	public static void main(String[] args) {

		Oder oder = new Oder(101, 1233.2, "yogesh@gmail.com");

		OrderServicess orderServicess = new OrderServicess();
		PaymentServices paymentServices = new PaymentServices();
		NotificationsServicesss notificationsServicesss = new NotificationsServicesss();

		orderServicess.createOrder(oder);
		paymentServices.processpayment(oder);
		notificationsServicesss.sendEmail(oder);

	}

}
