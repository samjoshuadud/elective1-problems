
abstract class AbstractClass {
  
    AbstractClass() {
      System.out.println("This is the constructor of the abstract class");
  }

  abstract void a_method();

  void another_method() {
      System.out.println("This is a non-abstract method in the abstract class");
  }


}

class Subclass extends AbstractClass {
 void a_method() {
    System.out.println("This is an abstract method");

  }
}

public class Problem6 {
  public static void main(String[] args) {
    Subclass subclass = new Subclass();
    subclass.a_method();
    subclass.another_method();
  }
}
