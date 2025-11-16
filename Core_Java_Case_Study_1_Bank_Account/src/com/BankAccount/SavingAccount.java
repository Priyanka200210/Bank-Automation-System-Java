package com.BankAccount;

public class SavingAccount extends BankAccount{
	double minBal;
	static double Interest;
	
	static {
		Interest = 4;
	}
	
	
	public SavingAccount() {
		super();
		this.minBal = 0;
	}
	
	public SavingAccount(int accNo,String name,double balance,double minBal) {
		super(accNo,name,balance);
		this.minBal = minBal;
	}

	
	public double getMinBal() {
		return minBal;
	}

	public void setMinBal(double minBal) {
		this.minBal = minBal;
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
	public void deposit(double amount) throws InvalidDepositAmountException {
		if(amount>0)
		{
			this.balance+=amount;		
		}
		else {
			throw new InvalidDepositAmountException("Deposit amount must be positive!");
		}
	}
	
	@Override
	public String toString() {
		return super.toString()+" minBal=" + minBal + "]";
	}

	@Override
	public void withdraw(double amount) throws InsufficientBalanceException, InvalidTransactionException {
//		int flag = 0;
		if(amount<=0) {
			throw new InvalidTransactionException("Withdrawal amount must be positive.");
		}
		if(balance-amount>minBal) {
			balance -= amount;
			System.out.println("Amount Withdrawed Successfully!!");
		}
		else {
//			flag = -1;
			throw new InsufficientBalanceException("Can't withdraw below minimum balance of Rs. 10000");	
		}	
//		return flag;
	}
	
}
