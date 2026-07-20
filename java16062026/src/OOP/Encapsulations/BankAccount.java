package OOP.Encapsulations;

class BankAccount {
	private double balance;// hidden

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		balance += amount;
	}

}
