package com.Bill.model;
import java.time.LocalDate;



public class Bill {
    private Customer customer;
    private int units;
    private double amount;
    private LocalDate date;
    
	public Bill(Customer customer, int units) {
		super();
		this.customer = customer;
		this.units = units;
		 this.amount = calculateBill(units);
	        this.date = LocalDate.now();
	}
	 public Bill(Customer customer, int units, double amount, LocalDate date) {
	        this.customer = customer;
	        this.units = units;
	        this.amount = amount;
	        this.date = date;
	    }
	private double calculateBill(int units) {
        double bill = 0;
        if (units <= 100) bill = units * 1.5;
        else if (units <= 300) bill = 100 * 1.5 + (units - 100) * 2.5;
        else if (units <= 500) bill = 100 * 1.5 + 200 * 2.5 + (units - 300) * 4;
        else bill = 100 * 1.5 + 200 * 2.5 + 200 * 4 + (units - 500) * 6;

        return bill + 50; // Fixed charge
    }
	public Customer getCustomer() {
		return customer;
	}
	public int getUnits() {
		return units;
	}
	public double getAmount() {
		return amount;
	}
	public LocalDate getDate() {
		return date;
	}
	 public void displayBill() {
	        System.out.println("\n----- Electricity Bill -----");
	        customer.displayCustomer();
	        System.out.println("Units Consumed : " + units);
	        System.out.println("Bill Date      : " + date);
	        System.out.println("Total Amount   : ₹" + amount);
	    }
}