package com.codegnan.operatorexample;

import java.util.Scanner;

public class NumberCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number");
		int number = sc.nextInt();
		String result = (number > 0) ? "Positive" :
			            (number < 0) ? "Negative" :
			            	               "Zero";
		System.out.println("The number " + result);
		sc.close();
	}

}
