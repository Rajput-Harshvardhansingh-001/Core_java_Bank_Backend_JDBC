package com.wipro.bank.bean;
import java.util.*;
public class TransferBean{
	static Scanner s1 = new Scanner(System.in);
	private int transactionID;
	private String Account_Number;
	private String Beneficiary_account_number ; 
	private Date dateOfTransaction = new Date();
	private float amount;
	
	public void setTransactionID(int transactionID){
		this.transactionID=transactionID;
	}
	public int getTransactionId(){
		return transactionID;
	}
	
	public void setFromAccountNumber(String Account_Number){
		this.Account_Number=Account_Number;
	}
	public String getFromAccountNumber(){
		return Account_Number;
	}
	
	public void setToAccountNumber(String Beneficiary_account_number ){
		this.Beneficiary_account_number =Beneficiary_account_number ;
	}
	public String getToAccountNumber(){
		return Beneficiary_account_number ;
	}
	
	public void setDateOfTransaction(Date dateOfTransaction){
		this.dateOfTransaction = dateOfTransaction;
		
	}
	public Date getDateOfTransaction(){
		return dateOfTransaction;
	}
	
	public void setAmount(float amount){
		this.amount = amount;
	}
	public float getAmount(){
		return amount;
	}
}
