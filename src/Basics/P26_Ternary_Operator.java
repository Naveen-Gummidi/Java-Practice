package Basics;

import java.util.Scanner;

public class P26_Ternary_Operator {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age : ");
		int age = sc.nextInt();

		String result = (age <= 30) ? "Eligible to vote " : "not eligible to vote";
		System.out.println(result);
	}

}
