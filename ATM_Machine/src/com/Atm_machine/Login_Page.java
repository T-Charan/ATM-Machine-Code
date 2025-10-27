package com.Atm_machine;

import java.util.*;
import DataBase_Connection.Login_Page_DB;

public class Login_Page {
	
	static int User_Pin ;
	static String User_Name;
	static Scanner Entry = new Scanner(System.in);
	
	public  void Generate_ATM_pin() throws Exception {
		System.out.println("Enter the New ATM pin"); 
		int NewPin =0, RePin =0 ,Amount= 0 ;
		String NewUser = null ;
		
				try {
						NewPin = Entry.nextInt();
					}catch(InputMismatchException e) {
						System.out.println("Kindly Enter Numerical Values");
					}catch(Exception e) {
						System.out.println(e);
					}
							
					if(NewPin < 1000 || NewPin > 9999) { 						// check whether user enter 4 digit number
						System.out.println("Kindly Enter your 4 Digit User Pin");
						System.exit(0);
					}	
		System.out.println("ReEnter the New ATM pin");		
		
					try {
						RePin = Entry.nextInt();
					}catch(InputMismatchException e) {
						System.out.println("Kindly Enter Numerical Values");
					}catch(Exception e) {
						System.out.println(e);
					}
					
					if(RePin < 1000 || RePin > 9999) {							
						System.out.println("Kindly ReEnter your 4 Digit User Pin");
						System.exit(0);
					}
		if(NewPin == RePin) {													// if both pin match it continue
			User_Pin = NewPin;													//store  the value in User_Pin				
					System.out.println("Enter the New User Name");
					Entry.nextLine();
					try {
						NewUser = Entry.nextLine();
					}catch(InputMismatchException e) {
						System.out.println("Kindly Enter thr");
					}catch(Exception e) {
						System.out.println(e);
					}

					User_Name = NewUser; 										//store  the value in user name
					System.out.println("Enter the Initial Deposit Amount");
					
					try {
						Amount = Entry.nextInt();
					}catch(InputMismatchException e) {
						System.out.println("Kindly Enter Numerical Values");
					}catch(Exception e) {
						System.out.println(e);
					}
						
					Login_Page_DB.new_user(User_Pin, Amount , User_Name);		// store the 3 value in database
		}else{
					System.out.println("Kindly provide same ATM pin");
					System.exit(0);
				}			
		}			

	public  void Enter_ATM_pin() throws Exception {
		int SavedPin= 0;
		String SavedName = null;
			System.out.println("Enter your ATM Pin");
			
			try {
				SavedPin = Entry.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("Kindly Enter Numerical Values");
			}catch(Exception e) {
				System.out.println(e);
			}
			
													
		if(SavedPin < 1000 || SavedPin > 9999) {								// check whether user enter 4 digit number
				System.out.println("Kindly Enter your 4 Digit User Pin");
				System.exit(0);
			}
			
			System.out.println("Enter your ATM User Name");
			Entry.nextLine();
			try {
				 SavedName = Entry.nextLine();
			}catch(InputMismatchException e) {
				System.out.println("Kindly Enter Alphabetical Value");
			}catch(Exception e) {
				System.out.println(e);
			}
			
			User_Pin = SavedPin;
			User_Name = SavedName;
			
			Login_Page_DB.old_user(User_Pin , User_Name);						//check whether the given details match with database 
		}
}		
