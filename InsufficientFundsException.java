package com.wipro.bank.util;
import java.util.*;
public class InsufficientFundsException extends Exception{
	String message=null;
	public String toString(){
		return message;
		
	}
	public InsufficientFundsException(){
		message="INSUFFICIANT FUNDS ";
	}
}