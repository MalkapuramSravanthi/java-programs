package day1;

import java.util.Scanner;

public class grades {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("enter the marks : ");
    int marks = input.nextInt();
    if(marks>=90){
      System.out.println("grade A ");
    }
    else if (marks>=80) {
      System.out.println("grade B");
      
    }
    else if (marks>=70) {
      System.out.println("grade C ");
    }
    else if (marks>=60) {
      System.out.println("grade D");
    }
    else{
      System.out.println("fail ");
    }

    input.close();
  }
  
}
