package day1;

import java.util.Scanner;

public class countdigits {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the value: ");
    int n = sc.nextInt();
    int count = 0;

    if (n == 0) {
      count = 1; // because 0 has 1 digit
    } else {
      while (n > 0) {
        n = n / 10;
        count++;
      }
    }

    System.out.println("Number of digits: " + count);
    sc.close();
  }
}
