package Basics;

public class Swap_two_numbers {

	public static void main(String[] args) {
		
		int a = 10;
		int b =20;
		int temp;
		
		System.out.println("Before swapping the value of a is : " + a);
		System.out.println("Before swapping the value of b is : " + b);
		
		temp = a;
		a = b;
		b = temp;
		
		System.out.println("After swapping the value of a is : " + a);
		System.out.println("After swapping the value of b is : " + b);
		

	}

}
