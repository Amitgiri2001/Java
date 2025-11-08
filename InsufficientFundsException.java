package account;

/**
 * Thrown when an account does not have enough funds to complete an operation.
 */
public class InsufficientFundsException extends RuntimeException {
	public InsufficientFundsException(String message) {
		super(message);
	}
}
