package day01;

public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        if (!isValidAccountNumber(accountNumber)) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        if(!isValidOwnerName(ownerName)){
            throw new IllegalArgumentException("Owner name cannot be empty");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    private static boolean isValidAccountNumber(String accountNumber) {
        return accountNumber != null && !accountNumber.trim().isEmpty();
    }
    private static boolean isValidOwnerName(String ownerName) {
        return ownerName != null && !ownerName.trim().isEmpty();
    }
    public boolean hasSufficientBalance(double amount) {
        return amount > 0 && balance >= amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || !hasSufficientBalance(amount)) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + "\nOwner Name: " + ownerName
                + "\nBalance: " + balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC001", "Chetra", 1000);
        account.deposit(500);
        account.withdraw(200);
        System.out.println(account);
    }
}