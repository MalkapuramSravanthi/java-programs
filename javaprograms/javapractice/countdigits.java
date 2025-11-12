public class countdigits {
    public static int countd(int n) {
        int count = 0;
        if (n == 0) {
            return 1;
        }
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 123;
        countd(n);
        int result = countd(n);
        System.out.println(result);


    }
}
