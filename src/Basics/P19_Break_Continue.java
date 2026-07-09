package Basics;

public class P19_Break_Continue {

	public static void main(String[] args) {

		int a = 6;
		int b = 9;

		for (int i = 0; i <= 10; i++) {

			if (a == i) {
				continue;
			}

			if (b == i) {
				break;
			}
			System.out.println(i);
		}

	}

}
