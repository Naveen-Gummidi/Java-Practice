package Basics;

public class P03_DataTyes {

	public static void main(String[] args) {
		// Data Types in Java
		byte number = 44; // 1 byte
		short shortNumber = 4444; // 2 bytes
		int intNumber = 444444444; // 4 bytes
		long longNumber = 4444444444444444444L; // 8 bytes
		float floatNumber = 3.14f; // 4 bytes
		double doubleNumber = 3.141592653589793; // 8 bytes
		char character = 'A'; // 2 bytes
		boolean isTrue = true; // 1 bit

		// printing the values of the variables
		System.out.println("Byte Number: " + number);
		System.out.println("Short Number: " + shortNumber);
		System.out.println("Int Number: " + intNumber);
		System.out.println("Long Number: " + longNumber);
		System.out.println("Float Number: " + floatNumber);
		System.out.println("Double Number: " + doubleNumber);
		System.out.println("Character: " + character);
		System.out.println("Boolean: " + isTrue);

		// printing the size of the data types
		System.out.println("Size of byte: " + Byte.BYTES + " bytes");
		System.out.println("Size of short: " + Short.BYTES + " bytes");
		System.out.println("Size of int: " + Integer.BYTES + " bytes");
		System.out.println("Size of long: " + Long.BYTES + " bytes");
		System.out.println("Size of float: " + Float.BYTES + " bytes");
		System.out.println("Size of double: " + Double.BYTES + " bytes");
		System.out.println("Size of char: " + Character.BYTES + " bytes");
		System.out.println("Size of boolean: " + 1 + " bit");

		// printing the max values of the data types
		System.out.println("Max value of byte: " + Byte.MAX_VALUE);
		System.out.println("Max value of short: " + Short.MAX_VALUE);
		System.out.println("Max value of int: " + Integer.MAX_VALUE);
		System.out.println("Max value of long: " + Long.MAX_VALUE);
		System.out.println("Max value of float: " + Float.MAX_VALUE);
		System.out.println("Max value of double: " + Double.MAX_VALUE);
		System.out.println("Max value of char: " + (int) Character.MAX_VALUE);
		System.out.println("Max value of boolean: " + true);

	}

}
