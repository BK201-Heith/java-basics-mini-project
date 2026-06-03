package com.banking;

public class Transaction {

	protected int transactionId;
	protected int AccountNumber;
	protected String transactionType;
	protected double Amount;
	public Transaction(int transactionId, int accountNumber, String transactionType, double amount) {
		super();
		this.transactionId = transactionId;
		AccountNumber = accountNumber;
		this.transactionType = transactionType;
		Amount = amount;
	}
	public int getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}
	public int getAccountNumber() {
		return AccountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		AccountNumber = accountNumber;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public double getAmount() {
		return Amount;
	}
	public void setAmount(double amount) {
		Amount = amount;
	}

	


}