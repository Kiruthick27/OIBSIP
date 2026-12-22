package com.oasis.atm;

import java.util.ArrayList;

public class Bank {
	
	private ArrayList<Account> accounts = new ArrayList<>();

	public ArrayList<Account> getAccounts() {
		return accounts;
	}

	public void setAccounts(ArrayList<Account> accounts) {
		this.accounts = accounts;
	}
	
	public Bank() {
		
	}
	
	public void addAccount(Account account){
		accounts.add(account);
	}
	
	public Account findAccount(String accountNum) {
			
		for(int i=0;i<accounts.size();i++) {
			if(accountNum.equals(accounts.get(i).getAccountNum())) {
				return accounts.get(i);
			}
		}
		return null;
		
		}
	
}
