package com.demo.beans;

public class Account {
    private int account_no;
    private String Bank_name;
    private String branch_city;
	
    public Account() {
		super();
	}

	public Account(int account_no, String bank_name, String branch_city) {
		super();
		this.account_no = account_no;
		Bank_name = bank_name;
		this.branch_city = branch_city;
	}

	public int getAccount_no() {
		return account_no;
	}

	public void setAccount_no(int account_no) {
		this.account_no = account_no;
	}

	public String getBank_name() {
		return Bank_name;
	}

	public void setBank_name(String bank_name) {
		Bank_name = bank_name;
	}

	public String getBranch_city() {
		return branch_city;
	}

	public void setBranch_city(String branch_city) {
		this.branch_city = branch_city;
	}

	@Override
	public String toString() {
		return "Account [account_no=" + account_no + ", Bank_name=" + Bank_name + ", branch_city=" + branch_city + "]";
	}
    
    
    
    
}
