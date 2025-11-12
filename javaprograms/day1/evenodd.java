package day1;

import java.util.Scanner;

public class evenodd {
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.print("enter the number : ");
    int x = sc.nextInt();
    
    if(x%2==0){
      System.out.println("given number is even");
    }else{
      System.out.println("given number is odd");
    }

    sc.close();

  }
  
}
