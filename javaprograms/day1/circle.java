package day1;

import java.util.Scanner;

public class circle {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("enter radius : ");
    double r = input.nextDouble();
    double area = 3.14*r*r;
    System.out.println("area of circle is " + area);
    input.close();
  }
  
}
