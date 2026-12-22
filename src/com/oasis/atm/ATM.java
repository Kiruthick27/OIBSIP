package com.oasis.atm;
import java.time.LocalDateTime;

public class ATM {
	
	private Bank bank;
	private Account currecntacc;
	
	
	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	public Account getCurrecntacc() {
		return currecntacc;
	}
	public void setCurrecntacc(Account currecntacc) {
		this.currecntacc = currecntacc;
	}
	
	public ATM(Bank bank) {
	    this.bank = bank;
	}
	
	public boolean login(String userid, int userpin) {
		
		for(Account account: bank.getAccounts()) {
			if(account.getUserId().equals(userid) && account.getPin()==userpin) {
				currecntacc=account;
				return true;
			}
		}
		
		return false;
		
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			double balance=currecntacc.getBalance()+amount;
			currecntacc.setBalance(balance);
			Transection transaction = new Transection("DEPOSIT", amount, LocalDateTime.now());

			currecntacc.addTransection(transaction);
			
			System.out.println("Amount Deposited Successfully");
		}else {
			System.out.println("Insufficient Funds");
		}
	}
	
	public void withdraw(double amount) {
		if(currecntacc.getBalance()>=amount && amount>0) {
			currecntacc.setBalance(currecntacc.getBalance()-amount);
			System.out.println("Amount Withdraw Successfully");
			Transection transection =new Transection("WITHDRAW", amount, LocalDateTime.now());
			
			currecntacc.addTransection(transection);
		}else {
			System.out.println("Insufficient Funds");
		}
		
	}
	
	public void trancfer(String account, double amount) {
		Account acc=bank.findAccount(account);
		if(acc!=null && currecntacc!=acc && currecntacc.getBalance()>=amount && amount>0) {
			currecntacc.setBalance(currecntacc.getBalance()-amount);
			acc.setBalance(acc.getBalance()+amount);
			System.out.println("Amount transfer Successfully");
			
			Transection transection =new Transection("TRANSACTION OUT", amount, LocalDateTime.now());
			currecntacc.addTransection(transection);
			
			Transection received = new Transection("TRANSACTION IN", amount, LocalDateTime.now());
			acc.addTransection(received);
		}else {
			System.out.println("Account Number is not valid");
		}
	}
	
	public void transectionHistory() {
		System.out.println("ID              TYPE            AMOUNT       DATE");
		System.out.println("----------------------------------------------------------");
		for(Transection tr :currecntacc.getTransactions()) {
			System.out.println(tr);
		}
	}
	public void checkBalance() {
	    System.out.println("Available Balance: ₹" + currecntacc.getBalance());
	}
	
}
