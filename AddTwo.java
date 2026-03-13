public class AddTwo{
   public static void main(String[] args)
   {
      StdOut.print("Type the first integer: ");
      int x = StdIn.readInt(); //NOT using command line input
      StdOut.print("Type the second integer: ");
      int y = StdIn.readInt();  
      int sum = x + y;
      StdOut.println("Their sum is " + sum);  //NOT using System.out.println
   }
}
