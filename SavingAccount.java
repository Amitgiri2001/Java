package account;

import java.math.BigDecimal;

/**
 * Savings account enforces a minimum balance (cannot withdraw below
 * MIN_BALANCE).
 */
public class SavingAccount extends BankAccount {

	private final BigDecimal MIN_BALANCE;

	public SavingAccount(BigDecimal initialBalance, BigDecimal minBalance) {
		super(initialBalance);
		this.MIN_BALANCE = (minBalance == null) ? BigDecimal.valueOf(100) : minBalance;
	}

	public SavingAccount(BigDecimal initialBalance) {
		this(initialBalance, BigDecimal.valueOf(100));
	}

	@Override
	public synchronized void deposit(BigDecimal amount) {
		validateAmount(amount);
		setBalance(getBalance().add(amount));
	}

	@Override
	public synchronized void withdraw(BigDecimal amount) throws InsufficientFundsException, InvalidAmountException {
		validateAmount(amount);
		BigDecimal prospective = getBalance().subtract(amount);
		if (prospective.compareTo(MIN_BALANCE) < 0) {
			throw new InsufficientFundsException("Withdrawal would breach minimum balance of " + MIN_BALANCE);
		}
		setBalance(prospective);
	}

	private void validateAmount(BigDecimal amount) {
		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be positive");
		}
	}
}
