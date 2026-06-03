package com.banking;

public class CurrentAccount extends Account{
		

	private static final long serialVersionUID = 573495517122705531L;
	protected double overdraft = 5000;

	public CurrentAccount(int accountNumber, double balance, Customer customer, double overdraft) {
		super(accountNumber, balance, customer);
		this.overdraft = overdraft;
		//System.out.println("SavingAccount Constructor");
		
	}

	@Override
	public void withdraw(double amount) {
		if (balance + overdraft - amount >= 1000) {
			balance -= amount;
		}
		else {
		//	System.out.println("Insufficient Balance for withdrawal");
			throw new IllegalArgumentException("Insufficient Balance for Withdrawal");
		}
		
	}
	
	@Override
	public String displayDetails(String custName) {
		return "Name: "+custName
		 +"\nAccount Number: "+accountNumber
		 +"\nBalance: "+balance
		 +"\nCurrent Account";
	}
	
	
}
