package oops;

class studentinfo {

	String name;
	int age;
	float marks;

	void display() {
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Marks : " + marks);
	}
}

public class P01_Class_And_Object {
	public static void main(String[] args) {

		studentinfo s1 = new studentinfo();
		s1.name = "John";
		s1.age = 20;
		s1.marks = 85.5f;

		studentinfo s2 = new studentinfo();
		s2.name = "Alice";
		s2.age = 22;
		s2.marks = 90.0f;

		System.out.println("Student 1 Information:");
		s1.display();
		System.out.println("----------------------------------");
		System.out.println("\nStudent 2 Information:");
		s2.display();

	}

}
