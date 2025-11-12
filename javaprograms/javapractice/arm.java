public class arm {
    public static void armstrong(int num) {
        int orginalnum=num;
        int n = num;
        int sum=0;
        int count = 0;
        while(n>0){
            n=n/10;
            count++;
        }
        while (num > 0) {
            int lastdigit = num%10;
            sum+=Math.pow(lastdigit,count);
            num=num/10;
        }
        if(orginalnum==sum){
            System.out.println("armstrong no");
        }else{
            System.out.println("not arm strong no");
        }
    }

    public static void main(String[] args) {
        int num =153;
        armstrong(num);
    }
}
