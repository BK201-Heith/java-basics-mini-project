package com.banking;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankApplication {

	public static void main(String[] args) {
		Scanner  sc = new Scanner(System.in);
		
		int accountNumber = 0;
		double balance = 0;
		int transactionId = 1;
		
		List<Customer> customers = new ArrayList<>();
		List<Account> accounts = new ArrayList<>();
		List<Transaction> transList = new ArrayList<>();
	
		Customer customer = null;
		Account account = null;
	
		while (true) {
			System.out.println("-----------------------\n"
					+ "1. Create Customer\n"
					+ "2. Create Account\n"
					+ "3. Deposit\n"
					+ "4. Withdraw\n"
					+ "5. Display Account Details\n"
					+ "6. Generate Mini Statement\n"
					+ "7. Save Accounts\n"
					+"8. Load Accounts\n"
					+ "9. Exit\n");
			System.out.println("Enter a number:");
			int num=1;
			
			try{
				num = Integer.parseInt(sc.nextLine());	
				if (num >= 2 && customer == null) {
					System.out.println("Create customer first.");
					continue;
				}
				else if (num >= 3 && account == null) {
					System.out.println("Create account first.");
					continue;
				}
			if(num==1) {
				System.out.println("Create a new Customer:");
				 System.out.println("enter UserID: ");
					int customerId = Integer.parseInt(sc.nextLine());
					
					 System.out.println("enter name: ");
						String customerName = sc.nextLine();
						
						System.out.println("enter gender: ");
							String gender = sc.nextLine();
							
							System.out.println("enter mobile number: ");
								int mobileNumber = Integer.parseInt(sc.nextLine());
				customer = new Customer(customerId,customerName,gender,mobileNumber);
				customers.add(customer);
				System.out.println("Customer created successfully.");
				System.out.println(customer);
				 
			} else if (num==2) {
				System.out.println("Select account type: "
				+"\n1. Savings Account"
				+"\n2. Current Account");
				
				int acctType = Integer.parseInt(sc.nextLine());
				
				System.out.println("enter account number:");
				accountNumber = Integer.parseInt(sc.nextLine());
				System.out.println("enter balance:");
				balance = Double.parseDouble(sc.nextLine());

				if(acctType == 1) {
					account = new SavingAccount(accountNumber,balance,customer);
				}
				else {
					account = new CurrentAccount(accountNumber,balance,customer,5000);

				}
				System.out.println("Account created successfully.");
				accounts.add(account);
				System.out.println(account);
			 
			} else if (num==3) {
				try{
				System.out.println("insert an amount to be deposited: ");
				double amount;
				account.deposit(amount= Double.parseDouble(sc.nextLine()));
				System.out.println("Enter transaction ID: ");
				transactionId = Integer.parseInt(sc.nextLine());
				Transaction transaction = new Transaction(transactionId, accountNumber, "Deposit", amount);
				transList.add(transaction);
				System.out.println("Amount deposited! Current Balance: "+account.balance);
				}
				catch(IllegalArgumentException e) {
					//e.printStackTrace();
				}
			} else if (num==4) {
				try {
				System.out.println("insert an amount to be withdraw: ");
				double amount;
				account.withdraw(amount= Double.parseDouble(sc.nextLine()));
				System.out.println("Enter transaction ID: ");
				transactionId = Integer.parseInt(sc.nextLine());
				Transaction transaction = new Transaction(transactionId, accountNumber, "Withdraw", amount);
				transList.add(transaction);
				System.out.println("Amount withdrawn! Current Balance: "+account.balance);
				}
				catch(IllegalArgumentException e) {
					//e.printStackTrace();
					e.getMessage();
					System.out.println("Insufficient amount for withdrawal!");
				}
			} else if (num==5) {
				System.out.println(account.displayDetails(customer.getCustomerName()));
				
			} else if (num==6) {
				System.out.println("Enter Account Number:");
				int accNum = Integer.parseInt(sc.nextLine());

				try (BufferedReader ar = new BufferedReader(
						new FileReader("accounts.csv"));
						BufferedReader cr = new BufferedReader(
								new FileReader("customers.csv"));
						BufferedReader tr = new BufferedReader(
								new FileReader("transactions.csv"));
						BufferedWriter sw = new BufferedWriter(
								new FileWriter("statement.csv"))
								) {
					String line;
					String strCustomerId = "";
					String strCustomerName = "";
					String strBalance = "";
					ar.readLine(); // Skip header

					while ((line = ar.readLine()) != null) {
						String[] data = line.split(",");
						if (Integer.parseInt(data[0]) == accNum) {
							strBalance = data[1];
							strCustomerId = data[2];
							break;
							}
						}

					if (strCustomerId.isEmpty()) {
						System.out.println("Account not found, create one or save current account before proceeding.");
						continue;
						}

					cr.readLine(); // Skip header

					while ((line = cr.readLine()) != null) {
						String[] data = line.split(",");
						if (data[0].equals(strCustomerId)) {
							strCustomerName = data[1];
							break;
							}
						}
				        
					System.out.println("\nMini Statement"
					+"\nAccount Number: " + accNum
					+"\nCustomer Name: " + strCustomerName
					+"\nBalance: " + strBalance
					+"\n-------------------------");

					sw.write("Mini Transaction Statement");
					sw.newLine();
					sw.write("Account Number,Customer Name,Balance");
					sw.newLine();
					sw.write(accNum+","+strCustomerName+","+strBalance);
					sw.newLine();
					sw.newLine();
					sw.write("Transaction ID,Transaction Type,Amount");
					sw.newLine();



					tr.readLine(); // Skip header
					while ((line = tr.readLine()) != null) {
						String[] data = line.split(",");
						if (Integer.parseInt(data[1]) == accNum) {
							System.out.println(data[0]+" | "+data[2]+" | "+data[3]);
							sw.write(data[0]+","+data[2]+","+data[3]);
							sw.newLine();
							}
						}
					System.out.println("\nMini statement generated successfully: statement.csv");
					} catch (IOException e) {
						e.printStackTrace();
						}
				} else if (num==7) {
					try(BufferedWriter cw = new BufferedWriter(
							new FileWriter("customers.csv"));
							BufferedWriter aw = new BufferedWriter(
									new FileWriter("accounts.csv"));
							BufferedWriter tw = new BufferedWriter(
									new FileWriter("transactions.csv"));
							ObjectOutputStream oos = new ObjectOutputStream(
									new FileOutputStream("accounts.ser"))
									) {
						cw.write("customer ID,Customer Name,Gender,Mobile");
						cw.newLine();
						for(Customer c:customers){
							cw.write(c.getCustomerid()+","+ c.getCustomerName()+","+c.getGender()+","+c.getMobileNmuber());
							cw.newLine();
							}
						aw.write("account Number,Balance,Customer ID");
						aw.newLine();
						for(Account a:accounts){
							aw.write(a.getAccountNumber()+","+a.getBalance()+","+a.getCustomer().getCustomerid());
							aw.newLine();
							}
						tw.write("transactionId,accountNumber,type,amount");
						tw.newLine();
						for(Transaction t:transList){
							tw.write(t.getTransactionId()+","+t.getAccountNumber()+","+t.getTransactionType()+","+t.getAmount());
							tw.newLine();
							}
						oos.writeObject(accounts);
						System.out.println("Accounts Saved Successfully");
						}
					catch(Exception e){
						e.printStackTrace();
						}
					} else if (num==8) {
						try(ObjectInputStream ois = new ObjectInputStream
								(new FileInputStream("accounts.ser"))){
							accounts =(List<Account>) ois.readObject();
							System.out.println("Accounts Loaded");
							
							for(Account a:accounts){
								System.out.println(a);
								}
							}
						catch(Exception e){
							e.printStackTrace();
							}
						} else if (num==9) {
							break;
							}
			}
			catch(NumberFormatException e) {
				System.out.println("Invalid character!");

				//e.printStackTrace();
			}
		}
	}
}
