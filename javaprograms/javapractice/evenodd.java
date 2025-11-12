import java.util.Scanner;

public class evenodd {
    public static void eoro(int num) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value : ");
        num = sc.nextInt();
        if(num%2==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
            
        }
    public static void main(String[] args) {
        int num = 0;
        eoro(num);
    }
}
