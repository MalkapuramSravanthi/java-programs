package day1;

import java.util.Scanner;

public class rs {
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("enter rupees :  ");
    float rupees = input.nextFloat();

    double usd = rupees /65.25;
    System.out.println(usd + "dollars");

    input.close();
  }
  
}
