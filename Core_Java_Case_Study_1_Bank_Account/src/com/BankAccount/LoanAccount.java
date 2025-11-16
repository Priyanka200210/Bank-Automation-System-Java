package com.BankAccount;

public class LoanAccount extends BankAccount{
	double approvedLoan;
	static double Interest;
	
	static {
		Interest = 4;
	}
	
	public LoanAccount() {
		super();
		this.approvedLoan = 0;
	}

	public LoanAccount(int accNo,String name,double balance,double approvedLoan) {
		super(accNo,name,balance);
		this.approvedLoan = approvedLoan;
	}

	public double getApprovedLoan() {
		return approvedLoan;
	}

	public void setApprovedLoan(double approvedLoan) {
		this.approvedLoan = approvedLoan;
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
		if(amount>0) {
			this.balance += amount;
		}
		else {
			throw new InvalidDepositAmountException("Deposit amount must be positive!");
		}
		
	}


	@Override
	public String toString() {
//		return super.toString();
		return super.toString()+" approvedLoan=" + approvedLoan + "]";
	}

	@Override
	public void withdraw(double amount) throws InsufficientBalanceException {
//		int flag = 0;
		if(approvedLoan + balance>= amount) {
			balance -= amount;
		}
		else {
//			flag = -1;
			throw new InsufficientBalanceException("Can't withdraw over approved loan!");
		}
		
//		return flag;
	}
	
	
	
		
}
