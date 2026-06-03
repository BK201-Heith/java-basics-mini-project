package com.banking.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.banking.Account;
import com.banking.SavingAccount;

class AccountTest {

	@Test
	void testDeposit() {
		Account acct = new SavingAccount(100, 1000, null);
		acct.deposit(500);
		assertEquals(1500, acct.getBalance());
		
	}

	@Test
	void testWithdraw() {
		Account acct = new SavingAccount(100, 2000, null);
		acct.withdraw(500);
		assertEquals(1500, acct.getBalance());
	
}

	@Test
	void testWithdrawThrow() {
		Account acct = new SavingAccount(100, 1000, null);
		assertThrows(IllegalArgumentException.class, ()->acct.withdraw(1000));
	
}
	
	// 1. Verify Deposit 2. Verify Savings Account Withdrawal 3. Verify Invalid	Withdrawal using assertThrows()
	

}
