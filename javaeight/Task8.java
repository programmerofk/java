import java.util.Scanner;

public class Task8 {
  static class Fraction {
    int numerator, denominator;

    Fraction(int numerator, int denominator) {
      this.numerator = numerator;
      this.denominator = denominator;
    }

    // by uran
    Fraction add(Fraction other) {
      int num = numerator * other.denominator + other.numerator * denominator;
      int den = denominator * other.denominator;
      return reduce(num, den);
    }

    static Fraction reduce(int num, int den) {
      int g = gcd(Math.abs(num), Math.abs(den));
      return new Fraction(num / g, den / g);
    }

    static int gcd(int a, int b) {
      while (b != 0) {
        int t = b;
        b = a % b;
        a = t;
      }
      return a;
    }

    @Override
    public String toString() {
      return numerator + "/" + denominator;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Fraction f1 = new Fraction(sc.nextInt(), sc.nextInt());
    Fraction f2 = new Fraction(sc.nextInt(), sc.nextInt());
    System.out.println(f1.add(f2));
  }
}