import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task11 {
  static class Date implements Comparable<Date> {
    private int day, month, year;

    public Date(int day, int month, int year) {
      this.day = day;
      this.month = month;
      this.year = year;
    }

    public boolean isValidDate() {
      if (month < 1 || month > 12 || day < 1 || year < 1)
        return false;
      return day <= daysInMonth(month, year);
    }

    private static int daysInMonth(int month, int year) {
      switch (month) {
        case 1:
        case 3:
        case 5:
        case 7:
        case 8:
        case 10:
        case 12:
          return 31;
        case 4:
        case 6:
        case 9:
        case 11:
          return 30;
        case 2:
          return isLeap(year) ? 29 : 28;
        default:
          return 0;
      }
    }

    private static boolean isLeap(int year) {
      return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public boolean updateDate(int d, int m, int y) {
      Date tmp = new Date(d, m, y);
      if (tmp.isValidDate()) {
        this.day = d;
        this.month = m;
        this.year = y;
        return true;
      }
      return false;
    }

    public String getDayOfWeek() {
      int d = day, m = month, y = year;
      if (m < 3) {
        m += 12;
        y -= 1;
      }
      int k = y % 100;
      int j = y / 100;
      int h = (d + 13 * (m + 1) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;
      String[] days = { "Saturday", "Sunday", "Monday", "Tuesday",
          "Wednesday", "Thursday", "Friday" };
      return days[h];
    }

    public int calculateDifference(Date otherDate) {
      return Math.abs(toDays(this) - toDays(otherDate));
    }

    private static int toDays(Date d) {
      int y = d.year, m = d.month;
      if (m <= 2) {
        y--;
        m += 12;
      }
      return 365 * y + y / 4 - y / 100 + y / 400
          + (153 * (m - 3) + 2) / 5 + d.day;
    }

    public void printDate() {
      String[] months = { "January", "February", "March", "April", "May", "June",
          "July", "August", "September", "October", "November", "December" };
      System.out.println(months[month - 1] + " " + day + ", " + year);
    }

    @Override
    public int compareTo(Date other) {
      if (year != other.year)
        return year - other.year;
      if (month != other.month)
        return month - other.month;
      return day - other.day;
    }

    @Override
    public String toString() {
      return String.format("%04d-%02d-%02d", year, month, day);
    }
  }

  public static void main(String[] args) {
    Date d1 = new Date(1, 1, 2023);
    Date d2 = new Date(29, 2, 2024);
    Date d3 = new Date(29, 2, 2023);
    Date d4 = new Date(31, 4, 2022);

    System.out.println("d1 valid: " + d1.isValidDate());
    System.out.println("d2 valid: " + d2.isValidDate());
    System.out.println("d3 valid: " + d3.isValidDate());
    System.out.println("d4 valid: " + d4.isValidDate());

    d1.printDate();
    System.out.println("Day of week: " + d1.getDayOfWeek());

    System.out.println("Update to 15 6 2025: " + d1.updateDate(15, 6, 2025));
    d1.printDate();

    Date a = new Date(1, 1, 2023);
    Date b = new Date(1, 1, 2024);
    System.out.println("Difference in days: " + a.calculateDifference(b));

    List<Date> list = new ArrayList<>();
    list.add(new Date(15, 5, 2020));
    list.add(new Date(1, 1, 2019));
    list.add(new Date(10, 10, 2020));
    list.add(new Date(5, 3, 2018));
    Collections.sort(list);

    System.out.println("Sorted dates:");
    for (Date d : list) {
      System.out.println(d);
    }
  }
}
// by uran