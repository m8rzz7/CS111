public class NumDigs {
    public static void main (String [] args){
        int num = Integer.parseInt(args[0]);
        int count = 0;
        int sum = 0;
        int dig;
        while (num > 0) {
            count ++;
            dig = num % 10;
            sum = sum + dig;
            num /= 10;
        }
        System.out.println("Number of digits is: " + count);
        System.out.println("Sum of the digits is: " + sum);
    }
}