package account;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Customer aggregate that holds multiple accounts.
 */
public class Customer {

	private String name;
	private String address;
	private String phone;
	private final List<BankAccount> accounts = new ArrayList<>();

	public Customer(String name, String address, String phone) {
		this.name = Objects.requireNonNull(name, "name required");
		this.address = address;
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = Objects.requireNonNull(name, "name required");
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public List<BankAccount> getAccounts() {
		return Collections.unmodifiableList(accounts);
	}

	public void addAccount(BankAccount account) {
		this.accounts.add(Objects.requireNonNull(account));
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Customer{name=").append(name).append(", address=").append(address).append(", phone=").append(phone)
				.append(", accounts=").append(accounts).append('}');
		return sb.toString();
	}
}
