package com.codegnan.operatorexample;

import java.util.Scanner;

public class DiscountCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter total shopping amount: ");
		double amount = sc.nextDouble();
		double discount = (amount >= 1000) ? 0.20 * amount :
				        (amount >= 500)  ? 0.10 * amount :
				        				       0.0;
		double finalAmount = amount - discount;
		System.out.println("Original Amount:  " + amount);
		System.out.println("Discount Applied: " + discount);
		System.out.println("Final Amount to Pay: " + finalAmount);
		sc.close();		    	   
	}
}
