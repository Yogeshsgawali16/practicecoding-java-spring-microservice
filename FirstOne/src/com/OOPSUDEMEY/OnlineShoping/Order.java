package com.OOPSUDEMEY.OnlineShoping;

public class Order {
	int OrderId;
	Customer customer;
	Payment payment;
	Product product;

	Order(int OrderId, Customer customer, Payment payment, Product product) {
		this.OrderId = OrderId;
		this.customer = customer;
		this.payment = payment;
		this.product = product;
	}

	void placeOder() {
		System.out.println("Order ID " + OrderId);
		customer.displayCustomer();
		payment.makePayment();
		product.display();
		System.out.println("Order placed successfully!");
	}
}
