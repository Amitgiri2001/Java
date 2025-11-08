package account;

import java.math.BigDecimal;

/**
 * Current account allows overdraft up to OVERDRAFT_ALLOWED (i.e., balance can
 * go negative to that limit).
 */
public class CurrentAccount extends BankAccount {

	private final BigDecimal OVERDRAFT_ALLOWED;

	public CurrentAccount(BigDecimal initialBalance, BigDecimal overdraftAllowed) {
		super(initialBalance);
		this.OVERDRAFT_ALLOWED = (overdraftAllowed == null) ? BigDecimal.valueOf(100) : overdraftAllowed.abs();
	}

	public CurrentAccount(BigDecimal initialBalance) {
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
		// prospective can be negative but not less than -OVERDRAFT_ALLOWED
		if (prospective.compareTo(OVERDRAFT_ALLOWED.negate()) < 0) {
			throw new InsufficientFundsException("Withdrawal would exceed overdraft limit of " + OVERDRAFT_ALLOWED);
		}
		setBalance(prospective);
	}

	private void validateAmount(BigDecimal amount) {
		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be positive");
		}
	}
}
