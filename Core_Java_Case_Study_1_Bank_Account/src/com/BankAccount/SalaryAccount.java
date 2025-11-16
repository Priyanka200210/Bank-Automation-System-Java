package com.BankAccount;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class SalaryAccount extends BankAccount{
	LocalDateTime lastTransactionDate;
	static double Interest;
	
	static {
		Interest = 4;
	}
	
	
	public SalaryAccount(){
		super();
		this.lastTransactionDate = LocalDateTime.now();
	}
	
	
	public SalaryAccount(int accNo,String name,double balance) {
		super(accNo,name,balance);
		this.lastTransactionDate = LocalDateTime.now();
	}
	
	public static double getInterest() {
		return Interest;
	}

	public static void setInterest(double interest) {
		Interest = interest;
	}

	@Override
	public double calInterest() {
		return balance*(Interest/100);
	}

	@Override
	public void deposit(double amount) throws InvalidDepositAmountException {
		if(amount<0) {
			throw new InvalidDepositAmountException("Deposit amount must be positive!");
		}
		
		if(isFreeze()) {
			this.balance += amount;
		}
		else {
			this.balance += amount;
			this.lastTransactionDate = LocalDateTime.now();
		}
		
	}

	@Override
	public void withdraw(double amount) throws InvalidTransactionException, AccountIsFrozenException {
//		int flag = 0;
		if(amount<=0) {
			throw new InvalidTransactionException("Withdrawal amount must be positive.");
		}
		
		if(isFreeze()) {
//			flag = -1;
			throw new AccountIsFrozenException("Your Account is Frozen you will not be able to perform withdraw operation!");
		}
		else {
			this.balance -= amount;
			System.out.println("Amount Withdrawed Successfully!!");
			this.lastTransactionDate = LocalDateTime.now();
		}
//		return flag;
	}


	public boolean isFreeze() {
		LocalDateTime currentDate = lastTransactionDate.now();
		long diff = lastTransactionDate.until(currentDate, ChronoUnit.SECONDS);
		if(diff>10) {
			return true;
		}
		
		return false;
	}


	@Override
	public String toString() {
		return super.toString()+" lastTransactionDate=" + lastTransactionDate + "]";
	}
	
	
}
