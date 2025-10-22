package com.codegnan.operatorexample;

import java.util.Scanner;

public class BankAccountStatus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your account balance: ");
		double balance = sc.nextDouble();
		String status = (balance >= 1000) ? "Good Standing" :
				        (balance >= 500)   ? "Low Balance" :
				        	                    "Account Overdrawn";
		System.out.println("Accouont Status: " + status);
		sc.close();
	}
}
