
class Circle {
  private double radius;
  private final double pi;

  Circle() {
    radius = 1.0;
    pi = 3.14;
  }


  void setRadius(double r) {
    this.radius = r;
  }

  double circumference() {
    return 2 * pi * radius;
  }

  void display() {
    System.out.println("Radius: " + radius);
    System.out.println("Circumference: " + circumference());
  }

  
}

public class Problem2 {
  public static void main(String[] args) {
    Circle c = new Circle();
    c.setRadius(5.0);
    c.display();
  }
}

