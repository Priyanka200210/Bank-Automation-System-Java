package com.BankAccount;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankOperations {
	Scanner sc = new Scanner(System.in);
	BankAccount [] acc = new BankAccount[10];
	int ctr = 0;
	int rctr = 0;
	DailyTransactionReport [] report = new DailyTransactionReport[20];
	
	public void OpenAccount(){
		int choice;
		System.out.println(" ---------------- Enter Account Type -------------------\n1. Saving Account\n2. Salary Account\n3. Current Account\n4. Loan Account\nEnter your choice: ");
		choice = sc.nextInt();
		switch(choice) {
		case 1:{
				try {
					createSavingAccount();
				} catch (InsufficientBalanceException e) {
					e.printStackTrace();
				} catch (AccountLimitException e) {
					e.printStackTrace();
				}
			break;
		}
		case 2:{
			try {
				createSalaryAccount();
			} catch (InsufficientBalanceException e) {
				e.printStackTrace();
			} catch (AccountLimitException e) {
				e.printStackTrace();
			}
			break;
		}
		case 3:{
			try {
				createCurrentAccount();
			} catch (InsufficientBalanceException e) {
				e.printStackTrace();
			} catch (AccountLimitException e) {
				e.printStackTrace();
			}
			break;
		}
		case 4:{
			try {
				createLoanAccount();
			} catch (AccountLimitException e) {
				e.printStackTrace();
			}
			break;
		}	
		default:
			System.out.println("Invalid Choice!!");
	  }
	}
	
	
	public void createSavingAccount() throws InsufficientBalanceException, AccountLimitException {
		if(ctr<10) {
			int accNo;
			String name = null;
			double balance = 0,minBal = 0;
			boolean flag = false;
			while(!flag) {
				try{
					System.out.println("Enter Account Holder Name: ");
					name = sc.nextLine();
					sc.nextLine();
					System.out.println("Enter Balance(minimum Rs. 10000): ");
					balance = sc.nextDouble();
					flag = true;
				}
				catch(InputMismatchException e) {
					sc.next();
					e.printStackTrace(); 
				}
						
			};
			
				if(balance>=10000) {
					minBal = 10000;
				}
				else {
					System.out.println("Please enter minimum Rs. 10000: ");
					balance = sc.nextDouble();
					if(balance>=10000) {
						minBal = 10000;
					}
				}
				
				if(minBal == 10000) {
					accNo = (int)(Math.random() * (99999 - 4 + 1)) + 5;
					acc[ctr++] = new SavingAccount(accNo,name,balance,minBal);
					System.out.println("Account Number: "+acc[ctr-1].getAccNo());
					
				}
				else {
					throw new InsufficientBalanceException("Can't create account below minimum balance of Rs. 10000");
				}
				
						
		}
		else {
			throw new AccountLimitException("Account Limit Exceeded!");
		}
				
	}

	public void createLoanAccount() throws AccountLimitException {
		if(ctr<10) {
			int accNo;
			String name = null;
			double loanamount = 0;
			boolean flag = false;
			while(!flag) {
				try {
					System.out.println("Enter Account Holder Name: ");
					name = sc.nextLine();
					sc.nextLine();
					System.out.println("Enter Loan Amount: ");
					loanamount = sc.nextDouble();
					flag = true;
				}
				catch(InputMismatchException e) {
					sc.next();
					e.printStackTrace();
				}		
			}
		
			accNo = (int)(Math.random() * (99999 - 4 + 1)) + 3;
			acc[ctr++] = new LoanAccount(accNo,name,0-loanamount,loanamount);
			System.out.println("Account Number: "+acc[ctr-1].getAccNo());
		}
		else {
			throw new AccountLimitException("Account Limit Exceeded!!");
		}
		
		
	}

	public void createCurrentAccount() throws InsufficientBalanceException, AccountLimitException {
		if(ctr<10) {
			int accNo;
			String name = null;
			double balance = 0;
			boolean flag = false;
			
			while(!flag) {
				try {
					System.out.println("Enter Account Holder Name: ");
					name = sc.nextLine();
					sc.nextLine();
					System.out.println("Enter Balance: ");
					balance = sc.nextDouble();
					flag = true;
				}
				catch(InputMismatchException e) {
					sc.next();
					e.printStackTrace();
				}
				
			}
			
			if(balance>0) {
				accNo = (int)(Math.random() * (99999 - 4 + 1)) + 3;
				acc[ctr++] = new CurrentAccount(accNo,name,balance);
				System.out.println("Account Number: "+acc[ctr-1].getAccNo());
			}
			else {
				throw new InsufficientBalanceException("Insufficient balance!");
			}
		}
		else {
			throw new AccountLimitException("Account Limit Exceeded!!");
		}
		
		
	}

	public void createSalaryAccount() throws InsufficientBalanceException, AccountLimitException {
		if(ctr<10) {
			int accNo;
			String name = null;
			double balance = 0;
			boolean flag = false;
			while(!flag) {
				try {
					System.out.println("Enter Account Holder Name: ");
					name = sc.nextLine();
					sc.nextLine();
					System.out.println("Enter Balance: ");
					balance = sc.nextDouble();
					flag = true;
					
				}catch(InputMismatchException e) {
					sc.next();
					e.printStackTrace();
				}		
			}
			
			if(balance>0) {
				accNo = (int)(Math.random() * (99999 - 4 + 1)) + 4;
				acc[ctr++] =  new SalaryAccount(accNo,name,balance);
				System.out.println("Account Number: "+acc[ctr-1].getAccNo());
				
			}
			else {
				throw new InsufficientBalanceException("Insufficient Balance!!");
			}
		}
		else {
			throw new AccountLimitException("Account Limit Exceeded!!");
		}
		
	}

	public void LoginAsUser() throws InvalidAccountNumberException {
		int accNo;
		System.out.println("Enter Account Number: ");
		accNo = sc.nextInt();
		
		int index = searchAccount(accNo);
		if(index == -1) {
			throw new InvalidAccountNumberException("Invalid Account Number!!"); 
		}
		
		int choice = -1;
		do {
			System.out.println("\n1. Deposit Money\n2. Withdraw Money\n3. Calculate Interest\n4. Check Balance\n5. Close Account\n0. To Exit\nEnter your choice: ");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:{
				try {
					depositMoney(acc[index]);
				} catch (InvalidDepositAmountException e) {
					e.printStackTrace();
				} catch (ReportLimitException e) {
					e.printStackTrace();
				}
				break;
			}
			case 2:{
				try {
					withdrawMoney(acc[index]);
				} catch (InsufficientBalanceException | InvalidTransactionException | OverdraftLimitExceededException
						| AccountIsFrozenException e) {
					e.printStackTrace();
				} catch (ReportLimitException e) {
					e.printStackTrace();
				}
				break;
			}
			case 3:{
				try {
					calculateInterest(acc[index]);
				} catch (InterestCalculationException e) {
					e.printStackTrace();
				}
				break;
			}
			case 4:{
				checkBalance(acc[index]);
				break;
			}
			case 5:{
				try {
					closeAccount(index,acc[index]);
				} catch (CloseAccountException e) {
					e.printStackTrace();
				}
				break;
			 }
			}
		}while(choice!=0);
	}

	public void LoginAsAdmin() throws InvalidAccountNumberException {
		int accNo = 9953;
		System.out.println("Enter Account Number: ");
		accNo = sc.nextInt();
	
		if(accNo == 9953) {
			int choice;
			System.out.println("\n1. Show All Account Details\n2. Show Daily Transaction Report\nEnter your choice: ");
			choice = sc.nextInt();
			if(choice == 1) {
				showAllAccountDetails();
			}
			else if(choice == 2) {
				showTransactionReport();
			}
			
		}
		else {
			throw new InvalidAccountNumberException("Invalid Account Number!!");
		}
		
	}
	
	public void showAllAccountDetails() {
		for(int i = 0;i<ctr;i++) {
			System.out.println(acc[i]);
		}
	}
	
	public void showTransactionReport() {
		for(int i = 0;i<rctr;i++) {
			System.out.println(report[i]);
		}
	}


	public void checkBalance(BankAccount bankAccount) {
		bankAccount.checkBalance();		
	}


	public void calculateInterest(BankAccount bankAccount) throws InterestCalculationException {
		if(bankAccount.balance>0) {
			System.out.println("Interest: "+bankAccount.calInterest());
		}
		else {
			throw new InterestCalculationException("Balance must be positive to calculate interest!");
		}
			
	}


	public void withdrawMoney(BankAccount bankAccount) throws InsufficientBalanceException, InvalidTransactionException, OverdraftLimitExceededException, AccountIsFrozenException, ReportLimitException {
		System.out.println("Enter amount to withdraw: ");
		double amount = sc.nextDouble();
		int flag = -1;
//		flag = bankAccount.withdraw(amount);	
		bankAccount.withdraw(amount);	
//		if(flag == 0 && rctr<20) {
//			report[rctr++] = new DailyTransactionReport(bankAccount.getAccNo(),"Withdraw",LocalDate.now(),amount);
//		}
		if(rctr<20) {
			report[rctr++] = new DailyTransactionReport(bankAccount.getAccNo(),"Withdraw",LocalDate.now(),amount);
		}
		else {
			throw new ReportLimitException("Report Limit Exceeded!");
		}
		
	}


	public void depositMoney(BankAccount bankAccount) throws InvalidDepositAmountException, ReportLimitException {
		System.out.println("Enter amount to deposit: ");
		double amount = sc.nextDouble();
			bankAccount.deposit(amount);
			System.out.println(amount+" is deposited successfully!!");	
			if(rctr<20) {
				report[rctr++] = new DailyTransactionReport(bankAccount.getAccNo(),"Deposit",LocalDate.now(),amount);
			}
			else {
				throw new ReportLimitException("Report Limit Exception!");
			}
	}

	public void closeAccount(int index,BankAccount bankAccount) throws CloseAccountException {
		if(bankAccount.getBalance()>=0) {
			for(int i = index;i<ctr;i++) {
				acc[i] = acc[i+1];
			}
			ctr--;
			System.out.println("Account No: "+bankAccount.getAccNo()+" is deleted Successfully!!");
		}
		else {
			throw new CloseAccountException("You can't close the account!! because your balance is: "+bankAccount.getBalance());
		}
		
	}
	
	public int searchAccount(int accNo) {
		for(int i =0;i<ctr;i++) {
			if(acc[i].getAccNo() == accNo) {
				return i;
			}
		}
		return -1;
	}
}
