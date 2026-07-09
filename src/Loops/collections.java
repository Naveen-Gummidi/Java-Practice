package Loops;

import java.util.ArrayList;
import java.util.List;

public class collections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> browser = new ArrayList();

		browser.add("chrome");
		browser.add("firefox");
		browser.add("edge");

		System.out.println("List of browsers : " + browser);

		browser.remove("edge");
		System.out.println("List of browsers after removing edge : " + browser);

	}

}
