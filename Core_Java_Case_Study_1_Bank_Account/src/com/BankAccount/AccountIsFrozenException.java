package com.BankAccount;

public class AccountIsFrozenException extends Exception {
	public AccountIsFrozenException(String msg){
		super(msg);
	}
}
