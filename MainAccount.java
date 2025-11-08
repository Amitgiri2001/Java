package account;

import java.math.BigDecimal;

public class MainAccount {
	public static void main(String[] args) {
		SavingAccount s1 = new SavingAccount(BigDecimal.valueOf(500));
		CurrentAccount c1 = new CurrentAccount(BigDecimal.valueOf(200));
		Customer customer = new Customer("Amit", "Kolkata", "9876565645");
		customer.addAccount(s1);
		customer.addAccount(c1);

		System.out.println(customer);

		// basic ops
		s1.deposit(BigDecimal.valueOf(200)); // 700
		System.out.println("s1 after deposit: " + s1.getBalance());

		try {
			s1.withdraw(BigDecimal.valueOf(650)); // should throw (700 - 650 = 50 < min balance 100)
		} catch (Exception e) {
			System.out.println("expected failure: " + e.getMessage());
		}

		try {
			c1.withdraw(BigDecimal.valueOf(250)); // overdraft allowed up to -100 -> 200 - 250 = -50 OK
			System.out.println("c1 after withdrawal: " + c1.getBalance());
		} catch (Exception e) {
			System.out.println("unexpected: " + e.getMessage());
		}

		// transfer from current to saving
		try {
			c1.transfer(BigDecimal.valueOf(50), s1);
			System.out.println("after transfer, c1: " + c1.getBalance() + ", s1: " + s1.getBalance());
		} catch (Exception e) {
			System.out.println("transfer failed: " + e.getMessage());
		}

		System.out.println("Final Customer: " + customer);
	}
}
