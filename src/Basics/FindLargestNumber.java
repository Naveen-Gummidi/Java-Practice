package Basics;

import java.util.Scanner;

public class FindLargestNumber {

	public static void main(String[] args) {

		System.out.println("Enter the number : ");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();

		System.out.println("Enter the number : ");
		int b = sc.nextInt();

		System.out.println("Enter the number : ");
		int c = sc.nextInt();

		if (a > b && a > c) {
			System.out.println(a + " is the largest number");
		} else if (b > a && b > c) {
			System.out.println(b + " is the largest number");
		} else {
			System.out.println(c + " is the largest number");
		}
	}
}
