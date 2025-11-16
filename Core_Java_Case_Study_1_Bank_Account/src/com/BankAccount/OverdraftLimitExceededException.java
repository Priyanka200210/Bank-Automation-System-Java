package com.BankAccount;

public class OverdraftLimitExceededException extends Exception {
	public OverdraftLimitExceededException(String msg){
		super(msg);
	}
}
