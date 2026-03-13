public class GCD{

 public static void main(String[] args)  {
 		System.out.print("Enter number 1: ");
 		int n1 = StdIn.readInt();
 		System.out.print("Enter number 2: ");
 		int n2 = StdIn.readInt();
        System.out.println("The GCD is: " + gcd(n1, n2));

    }
  /**
   Precondition: num1 >= 0, num2 >= 0
   Returns the greatest common divisor of num1 and num2
   */
   public static int gcd(int num1, int num2){
    if (num2 == 0){
      return num1;
    }
    int remainder = num1 % num2;
    return gcd(num2,remainder);
    }
 }