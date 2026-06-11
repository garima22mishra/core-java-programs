package pkg1;

public abstract class Shape {
	public abstract void drawShape();
	
}
class Circle extends Shape{
	public void drawShape() {
		System.out.println("Drawing a Circle");
	}
}
class Square extends Shape{
	public void drawShape() {
		System.out.println("Drawing a Square");
	}
}
class Rectangle extends Shape{
	public void drawShape() {
		System.out.println("Drawing a Rectangle");
	}
}
class ShapeFactory{
	public void drawShape(String shape) {
		
		String s0 = "Circle";
		String s1 = "Rectangle";
		String s2 = "Square";
		Circle c = new Circle();
		Rectangle r = new Rectangle();
		Square s = new Square();
		if(shape.equals(s0)) {
			c.drawShape();
		}
		else if(shape.equals(s1)) {
			r.drawShape();
		}
		else if(shape.equals(s2)) {
			s.drawShape();
		}
		else {
			System.out.println("Drawing "+shape+"is not supported");
		}
		}
	}
class Main{
	public static void main(String args[]) {
		ShapeFactory sobj = new ShapeFactory();
		sobj.drawShape("Circle");
	}
}
