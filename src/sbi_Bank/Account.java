package sbi_Bank;

public class Account {


	// using encapsulation to hide the data members and provide public methods to access and modify them
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	
	@Override
	public String toString() {
		return "Account No: " + accountNumber +
				", Name: " + accountHolderName +
				", Balance: " + balance + " Rs";
	}

	
    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method for name
    public void setAccountHolderName(String name) {
        this.accountHolderName = name;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Display method
    public void displayAccount() {
        System.out.println("Account No: " + accountNumber +
                ", Name: " + accountHolderName +
                ", Balance: " + balance + " Rs");
    
}
}