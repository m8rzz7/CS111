public class Palindrome {
    public static void main (String [] args){
        int num = Integer.parseInt(args [0]);
        int original = num;
        int rev = 0;
        int dig;
            if (num < 10){
            System.out.println(original + " is a palindrome");
        }
        else {
            while (num > 0){
                dig = num % 10;
                rev = rev * 10 + dig;
                num = num / 10;
                // System.out.println(rev);
            }
            // System.out.println(rev);
            if (rev == original ){
                System.out.println(original + "is a palindrome");
            }
            else {
                System.out.println(original + " is NOT a palindrome");
            }
        }
    }
}