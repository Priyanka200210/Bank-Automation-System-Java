package com.BankAccount;

public class AccountLimitException extends Exception {
	public AccountLimitException(String msg){
		super(msg);
	}
}
