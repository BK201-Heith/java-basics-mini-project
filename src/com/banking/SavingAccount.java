package com.banking;

public class SavingAccount extends  Account{
	
	private static final long serialVersionUID = 8591788517481832980L;

	public SavingAccount() {
		super();
	}

	public SavingAccount(int accountNumber, double balance, Customer customer) {
		super(accountNumber, balance, customer);
		//System.out.println("SavingAccount Constructor");
		
	}

	@Override
	public void withdraw(double amount) {
		if (balance - amount >= 1000) {
			balance -= amount;
		}
		else {
		//	System.out.println("Insufficient Balance for withdrawal");
			throw new IllegalArgumentException("Insufficient Balance for Withdrawal");
		}
		
	}
	
}
