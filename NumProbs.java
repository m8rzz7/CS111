public class NumProbs {
    public static void main (String[]args){
        //int f = factorial(5);
        StdOut.print("enter number: ");
        int f = StdIn.readInt();
        System.out.println("Factorial of "+ f + " is: "+ factorial(f));
        StdOut.print("enter base: ");
        double b = StdIn.readDouble();
        StdOut.print("enter exponent: ");
        int e = StdIn.readInt();
        System.out.println("Answer is: " + pow(b,e));

    }
    public static int factorial(int n){
        int product = 1;
        for (int i = 1; i <= n; i ++){
            product *= i;
        }
        return product;
    }
    public static double pow(double base, double exp){
        double product = 1;
        for (int i = 1; i <= exp; i++){
            product *= base;
        }
        return product;
    }
    
}
