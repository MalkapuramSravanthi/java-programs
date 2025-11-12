package day1;

import java.util.Scanner;

public class SI {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("enter P value : ");
    int P = input.nextInt();
    System.out.println("enter T value : ");
    int T = input.nextInt();
    System.out.println("enter R value : ");
    int R = input.nextInt();
    int SI =(P*T*R)/100;
    System.out.println(SI);
          input.close();

  }
  
}
