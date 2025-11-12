package day1;

public class palindrome {
    public static void main(String[] args) {
        String s = "aba";
        String ans = "";
        for (int i = s.length()-1; i >= 0; i--) {
            ans = ans + s.charAt(i);
        }
        if (ans.equals(s)) {
            System.out.println("yes");

        } else {
            System.out.println("no");
        }

    }
}

//another method

/*  boolean palindrome = true;
    string s= "abba";
    int n = s.length();
    for(int i=0;i<n/2;i++){
       if(s.charAt(i)!=s.charAt(n-i-1)){
                palindrome=false;
                break;
       }
    }
    if (palindrome){
       sout("yes");
    }else{
       sout("no");
    }

 */



