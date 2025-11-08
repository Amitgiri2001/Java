package account;

import java.math.BigDecimal;

public class WalletAcount extends BankAccount {

	public WalletAcount(BigDecimal initialBalance) {
		super(initialBalance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deposit(BigDecimal amount) {
		validateAmount(amount);
		setBalance(getBalance().add(amount));
	}

	@Override
	public void withdraw(BigDecimal amount) throws InsufficientFundsException, InvalidAmountException {
		validateAmount(amount);
		BigDecimal charges = amount.multiply(BigDecimal.valueOf(0.01));
		BigDecimal prospective = getBalance().subtract(amount).subtract(charges);
		if (prospective.compareTo(BigDecimal.ZERO) < 0) {
			throw new InsufficientFundsException("Insufficient funds for withdrawal");
		}

		setBalance(prospective);
	}

	private void validateAmount(BigDecimal amount) {
		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be positive");
		}
	}
}
