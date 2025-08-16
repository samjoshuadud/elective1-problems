

abstract class Parent{
  abstract void message();
}

class Firstsubclass extends Parent{
  void message() {
    System.out.println("This is the first subclass");
  }
}

class Secondsubclass extends Parent{
  void message() {
    System.out.println("This is the second subclass");
  }
}

public class Problem3 {
  public static void main(String[] args) {
    Parent p1 = new Firstsubclass();
    Parent p2 = new Secondsubclass();
    
    p1.message();
    p2.message();
  }
}
