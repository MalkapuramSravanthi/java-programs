package day1;

import java.util.Scanner;

public class rangeeven {
  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  System.out.println("enter starting range : ");
  int x = sc.nextInt();
  System.out.println("enter ending range : ");
  int y = sc.nextInt();
  for (int i=x;i<=y;i++){
    if(i%2==0){
      System.out.println("range is " + i);
    }
  }

  sc.close();
  }
}
