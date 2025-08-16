abstract class Mark {
  abstract double getPercentage();

}

class StudentA extends Mark {
  public double marks1, marks2, marks3, totalMarks, percentage;

  StudentA(double m1, double m2, double m3) {
    this.marks1 = m1;
    this.marks2 = m2;
    this.marks3 = m3;
  }


  double getPercentage() {
    this.totalMarks = marks1 + marks2 + marks3;
    this.percentage = (totalMarks / 300) * 100;
    return percentage;
  }
}

class StudentB extends Mark {
  public double marks1, marks2, marks3, marks4, totalMarks, percentage;
  StudentB(double m1, double m2, double m3, double m4) {
    this.marks1 = m1;
    this.marks2 = m2;
    this.marks3 = m3;
    this.marks4 = m4;
  }


  double getPercentage() {
    this.totalMarks = marks1 + marks2 + marks3 + marks4;
    this.percentage = (totalMarks / 400) * 100;
    return percentage;
  }
}


public class Problem5 {
  public static void main(String[] args) {
    Mark studentA = new StudentA(85, 90, 95);
    Mark studentB = new StudentB(80, 85, 90, 95);

    System.out.println("Student A Percentage: " + studentA.getPercentage() + "%");
    System.out.println("Student B Percentage: " + studentB.getPercentage() + "%");
  }
}


