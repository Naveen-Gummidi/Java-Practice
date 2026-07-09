package Loops;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		var number = 1200;
		var reverse = 0;

		while (number != 0) {
			var digit = number % 10;
			reverse = reverse * 10 + digit;
			number /= 10;
		}

		System.out.printf("The reverse of the number is: " + "%04d", reverse);
	}

}
