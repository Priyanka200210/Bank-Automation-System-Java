package com.BankAccount;

public class CurrentAccount extends BankAccount{
	double overdraftLimit;
	static double Interest;
	
	static {
		Interest = 4;
	}
	
	public CurrentAccount() {
		super();
		this.overdraftLimit = 10000;
	}
	
	public CurrentAccount(int accNo,String name,double balance) {
		super(accNo,name,balance);
		this.overdraftLimit = 10000;
	}

	public double getOverdraftLimit() {
		return overdraftLimit;
	}

	public void setOverdraftLimit(double overdraftLimit) {
		this.overdraftLimit = overdraftLimit;
	}
	
	
	public static double getInterest() {
		return Interest;
	}

	public static void setInterest(double interest) {
		Interest = interest;
	}

	@Override
	public double calInterest() {
		return this.balance*(Interest/100);
	}

	@Override
	public void deposit(double amount) throws InvalidDepositAmountException{
		if(amount>0) {
			this.balance += amount;
		}
		else {
			throw new InvalidDepositAmountException("Deposit amount must be positive!");
		}
			
	}

	@Override
	public void withdraw(double amount) throws OverdraftLimitExceededException {
//		int flag = 0;
		if(overdraftLimit + balance > amount) {
			balance -= amount;
			System.out.println("Amount Withdrawed Successfully!!");
		}
		else {
//			flag = -1;
			throw new OverdraftLimitExceededException("Overdraft limit exceeded!");
		}
//		return flag;
		
	}
	
	@Override
	public String toString() {
		return super.toString()+",  overdraftLimit=" + overdraftLimit + "]";
	}

	
	
	
	
}
