package com.OOPSUDEMEY.OnlineShoping;

public class OnlineShoping {
	public static void main(String[] args) {

		Address address = new Address("Pune", "MH", 401055);
		Customer customer = new Customer(101, "Yogesh", address);
		Product product = new Product(1011, "Laptop", 89097);
		Payment payment = new Payment("Creadit Card", 0);

		
		// Order order = new Order(5001, customer, paymemt, product);
		Order order = new Order(909, customer, payment, product);
		order.placeOder();

	}

}
