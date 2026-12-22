package com.oasis.atm;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Bank bank=new Bank();
		Account acc=new Account();
		acc.setUserId("user01");
		acc.setUserName("Arun");
		acc.setAccountNum("1001");
		acc.setPin(1234);
		acc.setBalance(100000.00);
		
		Account acc1=new Account();
		acc1.setUserId("user02");
		acc1.setUserName("tharun");
		acc1.setAccountNum("1002");
		acc1.setPin(12345);
		acc1.setBalance(100000.00);
		
		bank.addAccount(acc1);
		bank.addAccount(acc);
	
		ATM atm=new ATM(bank);
				
		boolean login = false;

		for (int i = 1; i <= 3; i++) {
		    System.out.println("Enter UserId:");
		    String userid = sc.nextLine();

		    System.out.println("Enter PIN:");
		    int pin = sc.nextInt();
		    sc.nextLine();

		    login = atm.login(userid, pin);

		    if (login) {
		        System.out.println("Login Successful!");
		        break;
		    } else {
		        System.out.println("Invalid User ID or PIN");
		        System.out.println("Attempts left: " + (3 - i));
		    }
		}

		if (!login) {
		    System.out.println("Your account is locked!");
		}
		if (login) {
			int num;
			do {
				
				System.out.println("1. Transaction History");
				System.out.println("2. Withdraw");
				System.out.println("3. Deposit");
				System.out.println("4. Transfer");
				System.out.println("5. Check Balance");
				System.out.println("6. Quit");
		    	num=sc.nextInt();
		    	switch (num) {
		    		case 1:
		    			atm.transectionHistory();
		    			break;

		    		case 2:
		    			//Withdraw
		    			System.out.println("Enter amount to withdraw:");
		    			double amount = sc.nextDouble();
		    			atm.withdraw(amount);
		    			break;

		    		case 3:
		    			//Deposit
		    			System.out.println("Enter the amount to Deposit:");
		    			double depositam=sc.nextDouble();
		    			atm.deposit(depositam);
		    			break;

		    		case 4:
		    			// Transfer
		    			System.out.println("Enter the Account number:");
		    			String number=sc.next();
		    			System.out.println("Enter the Transection amount:");
		    			double amt=sc.nextDouble();
		    			atm.trancfer(number, amt);
		    			break;
		    			
		    		case 5:
		    		    atm.checkBalance();
		    		    break;

		    		case 6:
		    			System.out.println("Thank you!");
		    			break;

		    		default:
		    			System.out.println("Invalid choice");
		    	}
		    }while(num!=6);
		}
		
	}
	
}
