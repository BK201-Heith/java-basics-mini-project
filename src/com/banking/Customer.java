package com.banking;

import java.io.Serializable;

public class Customer implements Serializable {
	
	private static final long serialVersionUID = 6415616331798509052L;
	
	protected int customerid;
	protected String customerName;
	protected String gender;
	protected int mobileNmuber;
	public Customer(int customerid, String customerName, String gender, int mobileNmuber) {
		super();
		this.customerid = customerid;
		this.customerName = customerName;
		this.gender = gender;
		this.mobileNmuber = mobileNmuber;
	}
	public int getCustomerid() {
		return customerid;
	}
	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getMobileNmuber() {
		return mobileNmuber;
	}
	public void setMobileNmuber(int mobileNmuber) {
		this.mobileNmuber = mobileNmuber;
	}
	@Override
	public String toString() {
		return customerName;
	}

	
}
