package com.codegnan.operatorexample;

import java.util.Scanner;

public class TemperatureCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the temperature(°C): ");
		double temp = sc.nextDouble();
		String result = (temp > 30) ?  "Hot" :
			            (temp >= 15) ? "Moderate" :
			            	               "Cold";
		System.out.println("The weather is " + result);
		sc.close();
	}
}