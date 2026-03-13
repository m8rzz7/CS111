/*************************************************************************
 *  Compilation:  javac CheckDigit.java
 *  Execution:    java CheckDigit 020131452
 *
 *  @author: Marz Pino
 *
 *  Takes a 12 or 13 digit integer as a command line argument, then computes
 *  and displays the check digit
 *
 *  java CheckDigit 048231312622
 *  0
 *
 *  java CheckDigit 9780470458310
 *  0
 * 
 *  java CheckDigit 9780470454310
 *  8
 * 
 *  Print only the check digit character, nothing else.
 *
 *************************************************************************/

public class CheckDigit {
    public static void main (String[] args) {
        long num = Long.parseLong(args[0]);
        long original = num;
        int sum1 = 0;
        for (int i = 0; num > 0; i++){
            sum1 += (num % 10);
            num = num / 100;
        }
        sum1 = (sum1 % 10);

        num = original;
        int sum2 = 0;
        for (int i = 0; num > 0; i ++){
            num = num /10;
            sum2 += (num % 10);
            num = num / 10;
        }
        sum2 = (sum2 % 10);
        sum2 = (sum2 * 3) % 10;

        int sum3;
        sum3 = (sum1 + sum2) % 10;
        System.out.println(sum3);
    }
}