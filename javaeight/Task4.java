import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task4 {
  static class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
      this.city = city;
      this.value = value;
    }

    int getTemperature() {
      return value;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Temperature> list = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      list.add(new Temperature(sc.next(), sc.nextInt()));
    }
    int max = Integer.MIN_VALUE;
    for (Temperature t : list) {
      if (t.getTemperature() > max)
        max = t.getTemperature();
    }
    for (Temperature t : list) {
      if (t.getTemperature() == max) {
        System.out.println(t.city + " " + t.value);
      }
    }
  }
}
// by uran