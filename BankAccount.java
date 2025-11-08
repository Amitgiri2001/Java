package account;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Base class for all account types. Encapsulates balance and provides safe
 * accessors.
 */
public abstract class BankAccount implements Transactionable {

	private final String accountId;
	private BigDecimal balance;

	protected BankAccount(BigDecimal initialBalance) {
		this.accountId = UUID.randomUUID().toString();
		this.balance = (initialBalance == null) ? BigDecimal.ZERO : initialBalance.max(BigDecimal.ZERO);
	}

	public String getAccountId() {
		return accountId;
	}

	public synchronized BigDecimal getBalance() {
		return balance;
	}

	/**
	 * Protected setter used by subclasses in validated operations.
	 */
	protected synchronized void setBalance(BigDecimal newBalance) {
		this.balance = newBalance;
	}

	/**
	 * Generic transfer implemented in base class to reuse withdraw/deposit rules.
	 */
	@Override
	public void transfer(BigDecimal amount, BankAccount to) throws InsufficientFundsException, InvalidAmountException {
		if (to == null)
			throw new IllegalArgumentException("Destination account must not be null");
		// withdraw will validate amount and business rules of source account
		this.withdraw(amount);
		// deposit in destination (destination may have its own rules, but deposit is
		// usually permissive)
		to.deposit(amount);
	}

	@Override
	public abstract void deposit(BigDecimal amount);

	@Override
	public abstract void withdraw(BigDecimal amount) throws InsufficientFundsException, InvalidAmountException;

	@Override
	public String toString() {
		return this.getClass().getSimpleName() + "{accountId=" + accountId + ", balance=" + balance + "}";
	}
}
