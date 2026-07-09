package Basics;

public class swap_twoNumbers_withOut_Temp {

	public static void main(String[] args) {

		int a = 101;
		int b = 205;

		System.out.println("Before swapping the value of a is : " + a);
		System.out.println("Before swapping the value of b is : " + b);

		a = a + b; // a now becomes 306
		b = a - b; // b becomes 101
		a = a - b; // a becomes 205

		System.out.println("After swapping the value of a is : " + a);
		System.out.println("After swapping the value of b is : " + b);

	}

}
