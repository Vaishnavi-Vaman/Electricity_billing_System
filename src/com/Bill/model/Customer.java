package com.Bill.model;

public class Customer {
	  private String name;
	  private String meterNumber;
	  private String address;
	  private String phone;
	  private String password;
	
	public Customer(String name, String meterNumber, String address, String phone,String password) {
		super();
		this.name = name;
		this.meterNumber = meterNumber;
		this.address = address;
		this.phone = phone;
		this.password = password;
	}
	
	public String getName() {
		return name;
	}
	public String getMeterNumber() {
		return meterNumber;
	}
	public String getAddress() {
		return address;
	}
	public String getPhone() {
		return phone;
	}
	public String getPassword() {
	    return password;
	}
	
	 public void displayCustomer() {
	        System.out.println("Name       : " + name);
	        System.out.println("Meter No   : " + meterNumber);
	        System.out.println("Address    : " + address);
	        System.out.println("Phone      : " + phone);
	        System.out.println("Password     : " + password);
	    }
}
