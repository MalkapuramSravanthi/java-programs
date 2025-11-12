package day1;

import java.util.Scanner;

public class compositiveno {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter value : ");
    int n= sc.nextInt();
    int count=0;
    for(int i=1;i<=n;i++){
      if(n%i==0){
        count++;
      }
    }
    if(count>2){
      System.out.println("compostive no");
    }
    else{
      System.out.println("not compositive no");
    }

    sc.close();
  }
  
}


