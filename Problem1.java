
class Triangle {
  double side1, side2, side3;
  Triangle(double side1, double side2, double side3) {
    this.side1 = side1;
    this.side2 = side2;
    this.side3 = side3;
  }
  double perimeter() {
    return side1 + side2 + side3;
  }

  double area() {
    double s = perimeter() / 2;
    return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
  }

  void display() {
    System.out.println("Triangle with sides: " + side1 + ", " + side2 + ", " + side3);
    System.out.println("Perimeter: " + perimeter());
    System.out.println("Area: " + area());
  }
}

public class Problem1 {
  public static void main(String[] args) {
    Triangle triangle = new Triangle(3, 4, 5);
    triangle.display();
  }
}
