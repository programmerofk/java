import java.util.Scanner;

public class Task10 {
  static class Book {
    String title, author;
    int year;

    Book(String title, String author, int year) {
      this.title = title;
      this.author = author;
      this.year = year;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    for (int i = 0; i < n; i++) {
      Book b = new Book(sc.next(), sc.next(), sc.nextInt());
      if (b.year > 2000) {
        System.out.println(b.title + " " + b.author + " " + b.year);
      }
    }
  }
}
// by uran