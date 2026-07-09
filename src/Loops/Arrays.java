package Loops;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = new ArrayList<String>();

		list.add("naveen");
		list.add("kumar");
		list.add("ase");
		list.add("naveen");

		System.out.println("List of names : " + list);

		Set<String> set = new HashSet();

		set.add("naveen");
		set.add("kumar");
		set.add("ase");
		set.add("kumar");

		System.out.println("Set of names : " + set);

		Map<String, Integer> map = new HashMap();
		map.put("success ", 200);
		map.put("failure ", 400);
		map.put("not found ", 404);
		map.put("success creation ", 201);

		System.out.println("Map of status codes : " + map);
		 

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println("value : " + entry.getKey() + " Key : " + entry.getValue());
		}
	}

}
