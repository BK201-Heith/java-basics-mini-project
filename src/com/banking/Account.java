package com.banking;
import java.io.Serializable;

public abstract class Account implements Serializable {
	
	private static final long serialVersionUID = 2104826237649046879L;
	protected int accountNumber;
	protected double balance;
	protected Customer customer;
	
	
	
	
	public Account() {
		
	}
	
	public Account(int accountNumber, double balance, Customer customer) {
		super();
	//	System.out.println("Account Constructor1");
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.customer = customer;
	}
	
//	public Account(int accountNumber, double balance) {
//		super();
//	//	System.out.println("Account Constructor2");
//		this.accountNumber = accountNumber;
//		this.balance = balance;
//	}

	public double deposit(double amount) {
		balance += amount;
		return balance;
	}
	
	public abstract void  withdraw(double amount);
	
	public String displayDetails(String custName) {
		return "Name: "+custName
		 +"\nAccount Number: "+accountNumber
		 +"\nBalance: "+balance
		 +"\nSavings Account";
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", balance=" + balance + ", customer=" + customer + "]";
	}	
	
	
}
