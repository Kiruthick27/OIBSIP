package com.oasis.atm;

import java.time.LocalDateTime;

public class Transection {
	private static int count = 0;
	
	private String transectionId;
	private String transectionType;
	private double amount;
	private LocalDateTime transectionDate;
	
	public String getTransectionId() {
		return transectionId;
	}
	public void setTransectionId(String transectionId) {
		this.transectionId = transectionId;
	}
	public String getTransectionType() {
		return transectionType;
	}
	public void setTransectionType(String transectionType) {
		this.transectionType = transectionType;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public LocalDateTime getTransectionDate() {
		return transectionDate;
	}
	public void setTransectionDate(LocalDateTime transectionDate) {
		this.transectionDate = transectionDate;
	}
	public Transection(String transactionType, double amount,
	        LocalDateTime transactionDate) {

	    this.transectionId = "T" + String.format("%03d", ++count);
	    this.transectionType = transactionType;
	    this.amount = amount;
	    this.transectionDate = transactionDate;
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "%-15s %-15s %-12.2f %s",
	        transectionId,
	        transectionType,
	        amount,
	        transectionDate
	    );
	}
}
