package atm;

import java.util.Scanner;

public class ATM {
	
	   private Bank bank;
	    private Scanner sc;

	    public ATM(Bank bank, Scanner sc) {
	        this.bank = bank;
	        this.sc = sc;
	    }

	    public void start() {

	        System.out.println("===== WELCOME TO ATM =====");

	        Account account = authenticate();

	        if (account == null) {
	            System.out.println("Access Denied!");
	            return;
	        }

	        System.out.println("\nWelcome, " + account.getName());

	        boolean running = true;

	        while (running) {

	            System.out.println("\n===== ATM MENU =====");
	            System.out.println("1. Transaction History");
	            System.out.println("2. Withdraw");
	            System.out.println("3. Deposit");
	            System.out.println("4. Transfer");
	            System.out.println("5. Quit");

	            System.out.print("Enter your choice: ");

	            int choice = readChoice();

	            switch (choice) {

	                case 1:
	                    account.showTransactions();
	                    break;

	                case 2:
	                    withdraw(account);
	                    break;

	                case 3:
	                    deposit(account);
	                    break;

	                case 4:
	                    transfer(account);
	                    break;

	                case 5:
	                    System.out.println("Thank you for using ATM!");
	                    running = false;
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }

	    private Account authenticate() {

	        for (int attempt = 1; attempt <= 3; attempt++) {

	            System.out.print("Enter User ID: ");
	            String userId = sc.nextLine();

	            System.out.print("Enter PIN: ");
	            String pin = sc.nextLine();

	            Account account = bank.getAccount(userId);

	            if (account != null && account.verifyPin(pin)) {
	                return account;
	            }

	            System.out.println("Incorrect User ID or PIN.");
	            System.out.println("Attempts remaining: " + (3 - attempt));
	        }

	        return null;
	    }

	    private void withdraw(Account account) {

	        System.out.print("Enter withdrawal amount: ");
	        double amount = readAmount();

	        if (amount <= 0) {
	            System.out.println("Enter a valid amount.");
	        } else if (account.withdraw(amount)) {
	            System.out.println("Withdrawal successful!");
	            showBalance(account);
	        } else {
	            System.out.println("Insufficient Funds!");
	        }
	    }

	    private void deposit(Account account) {

	        System.out.print("Enter deposit amount: ");
	        double amount = readAmount();

	        if (amount <= 0) {
	            System.out.println("Enter a valid amount.");
	            return;
	        }

	        account.deposit(amount);

	        System.out.println("Deposit successful!");
	        showBalance(account);
	    }

	    private void transfer(Account account) {

	        System.out.print("Enter recipient account ID: ");
	        String recipientId = sc.nextLine();

	        Account receiver = bank.getAccount(recipientId);

	        if (receiver == null) {
	            System.out.println("Recipient account not found.");
	            return;
	        }

	        if (receiver.getUserId().equals(account.getUserId())) {
	            System.out.println("Cannot transfer to your own account.");
	            return;
	        }

	        System.out.print("Enter transfer amount: ");
	        double amount = readAmount();

	        if (amount <= 0) {
	            System.out.println("Enter a valid amount.");
	        } else if (account.transfer(receiver, amount)) {
	            System.out.println("Transfer successful!");
	            showBalance(account);
	        } else {
	            System.out.println("Insufficient Funds!");
	        }
	    }

	    private void showBalance(Account account) {
	        System.out.println("Available Balance: Rs. " + account.getBalance());
	    }

	    private int readChoice() {
	        try {
	            return Integer.parseInt(sc.nextLine());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }

	    private double readAmount() {
	        try {
	            return Double.parseDouble(sc.nextLine());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }

}
