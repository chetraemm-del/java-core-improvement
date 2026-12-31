package day02;

import java.util.ArrayList;
import java.util.List;

abstract class Transaction {
    private String description;
    private double amount;

    public Transaction(String description, double amount){
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Amount cannot be negative"
            );
        }
        this.description = description;
        this.amount = amount;
    }

    public String getDescription(){
        return description;
    }

    public double getAmount(){
        return amount;
    }

    public abstract void showType();

    public void displayInfo() {
        System.out.println(description + ": " + amount);
    }
    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Income("Salary", 500));
        transactions.add(new Expense("Food", 25));
        transactions.add(new Expense("Salary", 200));
        transactions.add(new Expense("Drink", 25));
        transactions.add(new Expense("Salary", 200));
        transactions.add(new Expense("Food", 20));
        for(Transaction transaction : transactions){
            transaction.showType();
            transaction.displayInfo();
        }
    }
}
