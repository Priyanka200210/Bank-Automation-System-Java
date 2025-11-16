package com.BankAccount;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) throws InterruptedException {
			Scanner sc = new Scanner(System.in);
			
			BankOperations app = new BankOperations();
					
			int choice;
			do {
				System.out.println("\n1. Open Account\n2. Login As User\n3. Login As Admin\n0. To Exit\nEnter your choice: ");
				choice = sc.nextInt();
				
				switch(choice) {
				case 1:{
					app.OpenAccount();
					break;
				 }
				
				case 2:{
					try {
						app.LoginAsUser();
					} catch (InvalidAccountNumberException e) {
						e.printStackTrace();
					}
					break;
				 }
				
				case 3:{
					try {
						app.LoginAsAdmin();
					} catch (InvalidAccountNumberException e) {
						e.printStackTrace();
					}
					break;
				}
				
				case 0:{
					System.out.println("\nThank You!!");
					break;
				}
				
				default:
					System.out.println("Invalid Choice!!");			
				}
				
			}while(choice!=0);
	}

}
