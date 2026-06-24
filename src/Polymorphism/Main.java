package Polymorphism;

class Pen{
	String color;
	String type;
	
	public void write() {
		System.out.println("writing something");
	}
	
	public void printColor() {
		System.out.println(this.color);
	}
}

class Student{
	String name;
	int age;
	
	public void printInfo(String name) {
		System.out.println(name);
	}
	
	public void printInfo(int age) {
		System.out.println(age);
	}
	
	public void printInfo(String name, int age) {
		System.out.println(name+ " "+ age);
	}
	
}
public class Main {
public static void main(String[] args) {
	Student s=new Student();
	s.name="Fbf";
	s.age=234;
	
	s.printInfo(s.name, s.age);
}
}
