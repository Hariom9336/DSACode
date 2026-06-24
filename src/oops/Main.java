package oops;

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
	
	public void printName() {
		System.out.println(this.name);
		System.out.println(this.age);
	}
	
//	Student(String name, int age){
//		this.name=name;
//		this.age=age;
//		
//	}
	
	Student(Student s2){
		this.name=s2.name;
		this.age=s2.age;
	}
	Student(){
		
	}
}

public class Main {
	public static void main(String[] args) {
//		Pen p=new Pen();
//		p.color="blue";
//		p.type="gel";
//		
//		//p.write();
//		
//		Pen p1=new Pen();
//		p1.color="black";
//		p1.type="ballpoint";
//		
//		p.printColor();
//		p1.printColor();
		
		
//		Student s=new Student();
//		s.name="Har";
//		s.age=22;
//		
//		s.printName();
		
//		Student s=new Student("Har",22);    // Constructor
//		s.printName();
		
		
		Student s=new Student();    // copy Constructor
		s.name="Hariom";
		s.age=22;
		
		
		Student s1=new Student();
		s1.printName();
		
	}

}
