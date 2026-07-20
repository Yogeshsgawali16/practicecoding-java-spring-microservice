package single_Responsibilities.com;

public class Oder {

	private int orderId;
	private double amount;
	private String email;

	public Oder(int orderId, double amount, String email) {
		super();
		this.orderId = orderId;
		this.amount = amount;
		this.email = email;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Oder [orderId=" + orderId + ", amount=" + amount + ", email=" + email + "]";
	}

}
