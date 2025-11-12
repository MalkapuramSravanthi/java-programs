package day1;

import java.util.Scanner;

public class swap {
  public static void main(String[] args) {
     Scanner sc  = new Scanner(System.in);
     System.out.println("enter a value :  ");
     int a = sc.nextInt();
     System.out.println("enter b value :  ");
     int b = sc.nextInt();

     int t;
      t=a;
      a=b;
      b=t;
      System.out.println("a value is "+a);
      System.out.println("b value is "+b);


     sc.close();
  }
  
}