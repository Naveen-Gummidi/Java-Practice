package Basics;

import java.util.Scanner;

public class PositiveNegativeZero {

	public static void main(String[] args) {

		System.out.print("Enter the number : ");
		int num = new Scanner(System.in).nextInt();

		if (num > 0) {
			System.out.println(num + " is a positive number");
		} else if (num < 0) {
			System.out.println(num + " is a negative number");
		} else {
			System.out.println(num + " is zero");
		}

	}

}
