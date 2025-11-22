// A sample class shape which provides a method to get the shape's area
class Shape {
    public double getArea() {
        return 0;
    }
}
//a triangle with base and height
class Triangle extends Shape{ 
    private double base;
    private double height;
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
public double getArea() {
        return 0.5 * base * height;
    }
}
// A SQUARE is a shape with a specific side
class Square extends Shape {
    private double side;
    public Square(double side) {
        this.side = side;
    }
    public double getArea() {
        return side * side;
    }
}
class Main{
    public static void main (String[] args) {
      Shape[] shape = new Shape[2];
      shape[0] = new Square(5);
        shape[1] = new Triangle(2, 2);
        System.out.println("area of the square: " + shape[0].getArea());
        System.out.println("area of the triangle: " + shape[1].getArea()); 
    }
}