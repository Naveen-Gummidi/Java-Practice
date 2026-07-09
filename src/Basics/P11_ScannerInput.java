package Basics;

import java.util.Scanner;

public class P11_ScannerInput {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the name..");
		String name = sc.nextLine();

		System.out.print("Enter Age : ");
		int age = sc.nextInt();

		System.out.print("Enter Salary : ");
		double salary = sc.nextDouble();

		System.out.println("\n------Details------");
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Salary : " + salary);

		sc.close();

	}

}
