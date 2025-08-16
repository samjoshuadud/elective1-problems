
abstract class Bank {
  abstract void getBalance();
}

class BankA extends Bank {
  void getBalance() {
    System.out.println("Bank A balance: $100");
  }
}

class BankB extends Bank {
  void getBalance() {
    System.out.println("Bank B balance: $150");
  }
}

class BankC extends Bank {
  void getBalance() {
    System.out.println("Bank C balance: $200");
  }
}

public class Problem4 {
  public static void main(String[] args) {
    Bank bankA = new BankA();
    Bank bankB = new BankB();
    Bank bankC = new BankC();
    
    bankA.getBalance();
    bankB.getBalance();
    bankC.getBalance();
  }
}
