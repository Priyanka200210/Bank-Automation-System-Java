package com.BankAccount;

public class InvalidDepositAmountException extends Exception {
	public InvalidDepositAmountException(String msg) {
		super(msg);
	}
}
