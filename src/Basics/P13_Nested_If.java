package Basics;

import java.util.Scanner;

public class P13_Nested_If {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter your age----");
		int age = sc.nextInt();
		
		boolean hasLicense = sc.nextBoolean();

		if (age >= 18) {

			if (hasLicense) {
				System.out.println("You Can Drive");
			} else {
				System.out.println("Apply for License");
			}

		} else {
			System.out.println("Under Age");
		}

	}

}
