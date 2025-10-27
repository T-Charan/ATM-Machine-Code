package com.Atm_machine;

import java.util.Scanner;

import DataBase_Connection.User_Action_DB ;

public class User_Action{
	
	static Scanner input = new Scanner(System.in);
	
	public void Deposit() throws Exception {
	
		System.out.println("Enter Depoit amount");
		int Deposit_Amount = input.nextInt();
		
		if(Deposit_Amount<20000) {
		
			System.out.println("Enter your pin");
			int SavedPin = input.nextInt();
			input.nextLine();
			
			System.out.println("Enter your user name");
			String SavedName = input.nextLine();
			
			if(SavedPin == Login_Page.User_Pin && SavedName.equals(Login_Page.User_Name)) {
				User_Action_DB db = new User_Action_DB();
				db.Updation( Login_Page.User_Pin , Login_Page.User_Name ); 
				int Updated_Amount = User_Action_DB.available_amount + Deposit_Amount;
					
					db.Transaction(Login_Page.User_Pin, Updated_Amount,Login_Page.User_Name);	
				}else {
				System.out.println("Enter your correct User Pin ");
				System.exit(0);
				}
			}else {
				System.out.println("Deposit Limit has been exceeded");
				System.exit(0);
			}
		}
	
	public void Balance() throws Exception{
		System.out.println("Enter your pin");
		int SavedPin = input.nextInt();
		input.nextLine();
		
		System.out.println("Enter your Name");
		String SavedName = input.nextLine();
		
		if(SavedPin == Login_Page.User_Pin && SavedName.equals(Login_Page.User_Name)) {
				User_Action_DB db = new User_Action_DB();
				db.Check_Balance(Login_Page.User_Pin , Login_Page.User_Name);
			}else {
			System.out.println("Enter your correct User Name and User Pin ");
			System.exit(0);
		}
	}
	
	public  void WithDraw() throws Exception{
		System.out.println("Enter the amount to be withdraw");
		int Withdraw_Amount = input.nextInt();
		
		if(Withdraw_Amount<20000) {
		
			System.out.println("Enter your pin");
			int SavedPin = input.nextInt();
			input.nextLine();
			
			System.out.println("Enter your user name");
			String SavedName = input.nextLine();
			
			if(SavedPin == Login_Page.User_Pin && SavedName.equals(Login_Page.User_Name)) {
				User_Action_DB db = new User_Action_DB();
				db.Updation( Login_Page.User_Pin , Login_Page.User_Name ); 
				int Updated_Amount = User_Action_DB.available_amount - Withdraw_Amount;
				if(Updated_Amount<=0) {
					System.out.println("Insufficient Balance");
					System.exit(0);
				}
					
					db.Transaction(Login_Page.User_Pin, Updated_Amount,Login_Page.User_Name);	
				}else {
				System.out.println("Enter your correct User Pin and User pin ");
				System.exit(0);
				}
			}else {
				System.out.println("Deposit Limit has been exceeded");
				System.exit(0);
			}
		
		
	}
}
