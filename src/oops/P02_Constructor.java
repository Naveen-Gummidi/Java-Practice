package oops;

class Employee {

	String name;
	int age;

	Employee() {
		name = "not assigned" ;
		age = 0;
	}

	void display() {
		System.out.println("Employee Name : " + name);
		System.out.println("Employee Age  : " + age);
	}
}

public class P02_Constructor {

	public static void main(String[] args) {

		Employee emp = new Employee();
		emp.display();

	}
}
