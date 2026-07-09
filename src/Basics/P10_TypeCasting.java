package Basics;

public class P10_TypeCasting {

	public static void main(String[] args) {
		
		// Implicit Type Casting
		int a = 10;
		double b = a; // int to double
		System.out.println("Implicit Type Casting: " + b);
		
		// Explicit Type Casting
		double c = 10.5;
		int d = (int) c; // double to int
		System.out.println("Explicit Type Casting: " + d);
		

	}

}
