package com.BankAccount;

import java.time.LocalDate;

public class DailyTransactionReport {
	int accNo;
	String activity;
	LocalDate date;
	double amount;
	
	public DailyTransactionReport() {
		this.accNo = 0;
		this.activity = "";
		this.date = LocalDate.now();
		this.amount = 0;
	}

	public DailyTransactionReport(int accNo, String activity, LocalDate date, double amount) {
		this.accNo = accNo;
		this.activity = activity;
		this.date = date;
		this.amount = amount;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "DailyTransactionReport [accNo=" + accNo + ", activity=" + activity + ", date=" + date + ", amount="
				+ amount + "]";
	}
	
	
}
