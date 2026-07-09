package Basics;

public class P23_CommandLine_Arguments {

	public static void main(String[] args) {
		

		System.out.println("Total Arguments : " + args.length);

		for (String value : args) {

			System.out.println(value);

		}

		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		System.out.println("Sum = " + (a + b));
	}

}
