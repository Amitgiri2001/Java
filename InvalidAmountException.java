package account;

/**
 * Thrown when an amount is invalid (negative or zero).
 */
public class InvalidAmountException extends RuntimeException {
	public InvalidAmountException(String message) {
		super(message);
	}
}
