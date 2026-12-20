import java.util.Scanner;

public class Task5 {
  static class BankAccount {
    int accountNumber;
    int balance;

    // by uran
    BankAccount(int accountNumber, int balance) {
      this.accountNumber = accountNumber;
      this.balance = balance;
    }

    void deposit(int amount) {
      balance += amount;
    }

    void withdraw(int amount) {
      balance -= amount;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int initial = sc.nextInt();
    BankAccount acc = new BankAccount(1, initial);

    while (sc.hasNext()) {
      String op = sc.next();
      int amount = sc.nextInt();
      if (op.equals("deposit"))
        acc.deposit(amount);
      else if (op.equals("withdraw"))
        acc.withdraw(amount);
    }
    System.out.println(acc.balance);
  }
}