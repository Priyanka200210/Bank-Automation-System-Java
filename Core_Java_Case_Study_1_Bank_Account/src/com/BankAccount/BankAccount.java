package com.BankAccount;

public abstract class BankAccount {
	int accNo;
	String name;
	double balance;
	
	public BankAccount() {
		this.accNo = 0;
		this.name = "";
		this.balance = 0;
	}

	public BankAccount(int accNo, String name, double balance) {
		this.accNo = accNo;
		this.name = name;
		this.balance = balance;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	@Override
	public String toString() {
		return "[accNo=" + accNo + ", name=" + name + ", balance=" +  balance;
	}
	
	public abstract double calInterest();
	
	public abstract void deposit(double balance) throws InvalidDepositAmountException;
	
	public void checkBalance() {
		System.out.println("Balance: "+this.balance);
	}
	
	public abstract void withdraw(double amount) throws InsufficientBalanceException, InvalidTransactionException, OverdraftLimitExceededException, AccountIsFrozenException;
	
}
