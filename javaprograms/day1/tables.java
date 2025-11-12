package day1;

import java.util.Scanner;

public class tables {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("enter the n value : ");
    int n = input.nextInt();
    for(int i=1;i<=10;i++){
      System.out.println(n+"*"+i+"="+(n*i));
    }
    input.close();
  }
  
}
