package com.codegnan.operatorexample;

import java.util.Scanner;

public class TimeGreeting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the hour of the day (0-23): ");
		int hour = sc.nextInt();
		String greeting = (hour >= 5 && hour < 12) ? "Good Morning" :
			              (hour >= 12 && hour < 17) ? "Good Afternoon" :
			            	  (hour >= 17 && hour < 22) ? "Good Evening" :
			            		                          "Good Night";
		System.out.println("Greeting: " + greeting);
		sc.close();
	}
}
