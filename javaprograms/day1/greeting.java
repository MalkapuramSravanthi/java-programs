package day1;

import java.util.Scanner;

public class greeting {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("enter name : ");
    String name = input.nextLine();
    System.out.println(name + " good night");
          input.close();

  }
  
}
