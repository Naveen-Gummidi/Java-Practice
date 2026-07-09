package Basics;

public class P08_BitWiseOperators {

	public static void main(String[] args) {

		int a = 10; // 1010 in binary
		int b = 5; // 0101 in binary

		System.out.println("a = " + a);
		System.out.println("b = " + b);
		System.out.println("a & b: " + (a & b)); // Bitwise AND
		// 1010 & 0101 = 0000 = 0

		System.out.println("a | b: " + (a | b)); // Bitwise OR
		// 1010 | 0101 = 1111 = 15

		System.out.println("a ^ b: " + (a ^ b)); // Bitwise XOR
		// 1010 ^ 0101 = 1111 = 15

		System.out.println("~a: " + (~a)); // Bitwise NOT
		// ~a = a - 1
		// 1010 = 0101 = -11 (in two's complement)

		System.out.println("~b: " + (~b)); // Bitwise NOT
		// ~b = b - 1
		// 0101 = 1010 = -6 (in two's complement)

	}

}
