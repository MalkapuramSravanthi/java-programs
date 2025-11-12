import java.util.Scanner;

public class sum {

    public static int sumof() {
        Scanner sc = new Scanner(System.in);
        int num1= sc.nextInt();
        int num2= sc.nextInt();
        int c=num1+num2;
        System.out.println(c);
        return c;
    }

    public static void main(String[] args) {
        sumof();
    }

}

