package Basics;

import java.util.Scanner;

public class CheckEvenOdd {

	public static void main(String[] args) {

		System.out.print("Enter the number : ");
		int num = new Scanner(System.in).nextInt();

		if (num % 2 == 0) {
			System.out.println(num + " is an even number");
		} else {
			System.out.println(num + " is an odd number");
		}

	}

}
