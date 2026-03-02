import java.util.Scanner;

interface Atm {

	void createAccount();

	void displayDetails();

	void depositAmount();

	void withdrawAmount();

	void checkBalance();

	void pinChange();
}

class AtmClass implements Atm {

	static Scanner sc = new Scanner(System.in);

	PojoClass p = new PojoClass();

	boolean accountCreated = false;

	int attempts = 3;
	boolean isBlocked = false;

	@Override
	public void createAccount() {

		System.out.println("Enter the account number: ");
		p.setAccountNumber(sc.nextLong());

		System.out.println("Enter the name: ");
		p.setName(sc.next());

		System.out.println("Enter the PIN: ");
		p.setPin(sc.nextInt());

		System.out.println("Enter the balance: ");
		p.setBalance(sc.nextDouble());

		accountCreated = true;

		System.out.println("Account created!");
	}

	@Override
	public void displayDetails() {

		if (!accountCreated) {

			System.out.println("First create the account!");
			return;
		}

		System.out.println("Account number: " + p.getAccountNumber());
		System.out.println("Account Name: " + p.getName());
		System.out.println("Account Balance: " + p.getBalance());
	}

	private boolean validatePin() {

		if (!accountCreated) {
			System.out.println("Create the account first!");
			return false;
		}

		if (isBlocked) {

			System.out.println("Account is blocked!");
			return false;
		}

		System.out.println("Enter the PIN: ");
		int enteredPin = sc.nextInt();

		if (enteredPin == p.getPin()) {

			attempts = 3;
			return true;
		} else {
			attempts--;
			System.out.println("Incorrect PIN.");
			System.out.println("Attempts left: " + attempts);

			if (attempts == 0) {
				isBlocked = true;
				System.out.println("Account is blocked due to 3 wrong attempts!");
			}
			return false;
		}
	}

	@Override
	public void depositAmount() {

		if (!validatePin())
			return;

		System.out.println("Enter the deposit amount: ");
		double amount = sc.nextDouble();

		if (amount > 0) {
			p.setBalance(p.getBalance() + amount);

			System.out.println("Amount deposited!");
			System.out.println("Updated balance: " + p.getBalance());
		} else {
			System.out.println("Invalid amount!");
		}
	}

	@Override
	public void withdrawAmount() {

		if (!validatePin())
			return;

		System.out.println("Enter the amount to withdraw: ");
		double amount = sc.nextDouble();

		if (amount <= 0) {
			System.out.println("Invalid amount!");
			return;
		}

		if (amount <= p.getBalance()) {

			p.setBalance(p.getBalance() - amount);

			System.out.println("Withdrawal successful!");
			System.out.println("Remaining balance: " + p.getBalance());
		} else {
			System.out.println("Insufficient balance!");
		}
	}

	@Override
	public void checkBalance() {

		if (!validatePin())
			return;

		System.out.println("Available Balance amount : " + p.getBalance());
	}

	@Override
	public void pinChange() {

		if (!validatePin())
			return;

		System.out.println("Enter the new PIN: ");
		int newPin = sc.nextInt();

		p.setPin(newPin);
		System.out.println("PIN changed successfully!");
	}
}

class PojoClass {

	private long accountNo;
	private String name;
	private int pin;
	private double balance;

	void setAccountNumber(long accountNo) {
		this.accountNo = accountNo;
	}

	void setName(String name) {
		this.name = name;
	}

	void setPin(int pin) {
		this.pin = pin;
	}

	void setBalance(double balance) {
		this.balance = balance;
	}

	long getAccountNumber() {
		return accountNo;
	}

	String getName() {
		return name;
	}

	int getPin() {
		return pin;
	}

	double getBalance() {
		return balance;
	}
}

public class AtmProject {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		AtmClass atm = new AtmClass();

		while (true) {

			System.out.println("Welcome to ATM");
			System.out.println("1. Create Account");
			System.out.println("2. Display Details");
			System.out.println("3. Banking");
			System.out.println("4. Exit");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				atm.createAccount();
				break;

			case 2:
				atm.displayDetails();
				break;

			case 3:

				System.out.println("\n--- Banking Menu ---");
				System.out.println("1. Deposit");
				System.out.println("2. Withdraw");
				System.out.println("3. Check Balance");
				System.out.println("4. Change PIN");

				int opt = sc.nextInt();

				switch (opt) {

				case 1:
					atm.depositAmount();
					break;

				case 2:
					atm.withdrawAmount();
					break;

				case 3:
					atm.checkBalance();
					break;

				case 4:
					atm.pinChange();
					break;

				default:
					System.out.println("Invalid option entered!");
				}
				break;

			case 4:
				System.out.println("Thank you for using the ATM!");
				System.exit(0);
			}
		}
	}
}