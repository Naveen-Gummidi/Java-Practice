package Basics;

public class P20_Methods {

	// Static Method
	public static void display() {

		System.out.println("Hello There..........");
	}

	// non static method
	public void display1() {
		System.out.println("You printed 2nd method....");
	}

	public static void main(String[] args) {
		display();

		// using constructor to call non static
		P20_Methods method = new P20_Methods();
		method.display1();

	}

}
