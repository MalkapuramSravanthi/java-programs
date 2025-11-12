//public class swap {
//    public static void swap2(int a,int b) {
//         a=a+b;
//         b=a-b;
//         a=a-b;
//        System.out.println(a);
//        System.out.println(b);
//    }
//
//    public static void main(String[] args) {
//        int a= 5;
//        int b=10;
//        System.out.println(a);
//        System.out.println(b);
//        swap2(a,b);
//    }
//}



public class swap {
    public static void swap3(int a,int b) {
        int temp;
        temp=a;
        a=b;
        b=temp;
        System.out.println(a);
        System.out.println(b);

    }

    public static void main(String[] args) {
        int a=5;
        int b=10;
        System.out.println(a);
        System.out.println(b);
        swap3(a,b);
    }
}