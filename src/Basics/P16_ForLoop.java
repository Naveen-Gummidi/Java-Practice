package Basics;

import java.util.Scanner;

public class P16_ForLoop {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a value for Loop : ");
		int num = sc.nextInt();

		for (int i = 1; i <= num; i++) {
			System.out.println(i);

		}

	}

}
