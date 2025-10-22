package com.codegnan.operatorexample;

import java.util.Scanner;

public class AgeGroup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age: ");
		int age = sc.nextInt();
		String category = (age < 12) ? "Child" :
						  (age <= 19) ? "Teenager" :
						  (age <= 64) ? "Adult" :
						  "senior";
		System.out.println("Age group: " + category);
		sc.close();
		}
}
