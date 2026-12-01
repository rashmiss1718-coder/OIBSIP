package atm;

import java.util.ArrayList;

public class Account {
	
	private String userId;
	private String name;
	private String pin;
	private double balance;
	
	 private ArrayList<Transaction> transactions;

	    public Account(String userId, String name,
	                   String pin, double balance) {
	        this.userId = userId;
	        this.name = name;
	        this.pin = pin;
	        this.balance = balance;
	        this.transactions = new ArrayList<>();
	    }
	    
	    public String getUserId() {
	    	return userId;
	    }
	    
	    public String getName() {
	    	return name;
	    }
	    
	    public double getBalance() {
	    	return balance;
	    }
	    
	    public boolean verifyPin(String enteredPin) {
	    	return pin.equals(enteredPin);
	    }
	    
	    public void deposit(double amount) {
	    	balance += amount;
	    	transactions.add(new Transaction(
	    	"Deposit", amount, "Cash deposited"));
	    }
	    
	    public boolean withdraw(double amount) {
	        if (amount <= 0 || amount > balance) {
	            return false;
	        }

	        balance -= amount;
	        transactions.add(new Transaction(
	                "Withdraw", amount, "Cash withdrawn"));

	        return true;
	    }

	    public boolean transfer(Account receiver, double amount) {
	        if (amount <= 0 || amount > balance) {
	            return false;
	        }

	        balance -= amount;
	        receiver.balance += amount;

	        transactions.add(new Transaction(
	                "Transfer", amount,
	                "Transferred to " + receiver.userId));

	        receiver.transactions.add(new Transaction(
	                "Received", amount,
	                "Received from " + userId));

	        return true;
	    }

	    public void showTransactions() {
	        if (transactions.isEmpty()) {
	            System.out.println("No transactions available.");
	            return;
	        }

	        for (Transaction t : transactions) {
	            System.out.println(t);
	        }
	    }
}
