package Basics;

import java.util.Random;

public class P25_Random_Numbers {

	public static void main(String[] args) {

		Random rm = new Random();
		System.out.println("Random Integer : " + rm.nextInt(100));
		System.out.println("Random Boolean : " + rm.nextBoolean());
		System.out.println("Random float : " + rm.nextFloat());
		System.out.println("Random Double : " + rm.nextDouble());
		System.out.println("Random expo : " + rm.nextExponential());

	}

}
