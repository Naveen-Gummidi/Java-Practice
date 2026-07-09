package Loops;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		var value = 5;
		var fact = 1;

		for (var i = 1; i <= value; i++) {
			fact *= i;
		}

		System.out.println("The factorial of " + value + " is: " + fact);

	}
}
