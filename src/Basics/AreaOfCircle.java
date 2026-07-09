package Basics;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {

		System.out.print("Enter the radius of the circle : ");
		var r = new Scanner(System.in).nextDouble();
		var area = 3.14 * r * r;

		System.out.println("The area of the circle is : " + area);
	}

}
