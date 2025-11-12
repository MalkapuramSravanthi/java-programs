package day1;

import java.util.Scanner;

public class operators {
  public static void main(String[] args) {
    Scanner input =new Scanner(System.in);
    System.out.println("enter num1 : ");
    int num1 = input.nextInt();
    System.out.println("enter num2 : ");
    int num2 = input.nextInt();
    System.out.println("enter operator : ");
    char operator = input.next().charAt(0);  

    if(operator == '+'){
      System.out.println("addition: " +( num1+num2));
    }else if(operator=='-'){
      System.out.println("subtraction : " + (num1-num2) );
      
    }else{
      System.out.println("not define");
    }
          input.close();
  }
  
}
