

abstract class Shape {
  abstract double RectangleArea(double length, double breadth);

  abstract double SquareArea(double side);
  abstract double CircleArea(double radius);

}

class Subclass extends Shape {
  double RectangleArea(double length, double breadth) {
    return length * breadth;
  }

  double SquareArea(double side) {
    return side * side;
  }

  double CircleArea(double radius) {
    return Math.PI * radius * radius;
  }
}

public class Problem7 {
  public static void main(String[] args) {
    Subclass subclass = new Subclass();
    
    double rectangleArea = subclass.RectangleArea(5, 10);
    double squareArea = subclass.SquareArea(4);
    double circleArea = subclass.CircleArea(3);
    
    System.out.println("Rectangle Area: " + rectangleArea);
    System.out.println("Square Area: " + squareArea);
    System.out.println("Circle Area: " + circleArea);
  }
}
