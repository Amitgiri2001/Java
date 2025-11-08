package account;

/**
 * Contract for transactional operations on an account.
 */
public interface Transactionable {
	void deposit(java.math.BigDecimal amount);

	void withdraw(java.math.BigDecimal amount) throws InsufficientFundsException, InvalidAmountException;

	void transfer(java.math.BigDecimal amount, BankAccount to)
			throws InsufficientFundsException, InvalidAmountException;
}
