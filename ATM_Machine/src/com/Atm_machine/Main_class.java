package com.Atm_machine;
import java.util.Scanner;

public class Main_class {
	
	static Scanner input = new Scanner(System.in);
	static Login_Page Page = new Login_Page();
	static User_Action Action = new User_Action();
	
	public static void User_Login() throws Exception {
		
		System.out.println("Select your action");
		System.out.println("Option 1 =  Create ATM Pin ");
		System.out.println("Option 2 =  Enter your ATM Pin ");
		System.out.println("Enter 1 or 2 "); 
		System.out.println();	
		
		int userchoice = input.nextInt();
		if(userchoice == 1) {
			Page.Generate_ATM_pin();
		}else if(userchoice == 2 ) {
			Page.Enter_ATM_pin();
		}else {
			System.out.println("Choose correct option 1 or 2");
			System.exit(0);
		}	
	}
	
	public static void User_Transaction_Action() throws Exception {
		
		System.out.println("Welcome  What Do You Want To Do");
		System.out.println("");
		System.out.println("Option 1 =  Deposit ");
		System.out.println("Option 2 =  Withdraw the Amount ");
		System.out.println("Option 3 =  Check the Balance ");
		
		int userchoice1 = input.nextInt();
		
		if(userchoice1 == 1) {
			
			Action.Deposit();
		}else if(userchoice1 == 2) {
			User_Action Action = new User_Action();
			Action.WithDraw();
		}else if(userchoice1 == 3) {
			User_Action Action = new User_Action();
			Action.Balance();
		}
	}
		public static void main(String[] args) throws Exception {
			User_Login();
			User_Transaction_Action();

	
	}
}
