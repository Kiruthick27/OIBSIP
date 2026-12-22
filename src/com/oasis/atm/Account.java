package com.oasis.atm;

import java.util.ArrayList;

public class Account {
	
	private String userName;
	private String userId;
	private String accountNum;
	private double balance;
	private int pin;
	private ArrayList<Transection> transactions = new ArrayList<>();
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	
	public Account() {
		
	}
	public ArrayList<Transection> getTransactions() {
		return transactions;
	}
	public void setTransactions(ArrayList<Transection> transactions) {
		this.transactions = transactions;
	}
	
	public void addTransection(Transection transection) {
		transactions.add(transection);
	}
	
}
