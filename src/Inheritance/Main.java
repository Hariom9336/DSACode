package Inheritance;

class Shape{
	public void area() {
		System.out.println("display area");
	}
}

class Triangle extends Shape{
	public String color;

	public void area(int l, int h) {
		System.out.println(1/2*l*h);
	}
}

public class Main {
	public static void main(String[] args) {
		Triangle t = new Triangle();
        t.color = "red";

        System.out.println("Color: " + t.color);
        t.area(10, 5);
	}

}
