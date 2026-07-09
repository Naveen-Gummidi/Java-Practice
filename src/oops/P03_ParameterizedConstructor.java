package oops;

class employee {
	String name;
	String designation;

	employee(String n, String d) {
		name = n;
		designation = d;
	}

	void display() {
		System.out.println("Employee Name : " + name);
		System.out.println("Employee Designation : " + designation);
	}
}

public class P03_ParameterizedConstructor {

	public static void main(String[] args) {

		employee emp1 = new employee("naveen", "ase");
		employee emp2 = new employee("kumar", "ase");

		emp1.display();
		System.out.println("----------------------------");
		emp2.display();

	}

}
