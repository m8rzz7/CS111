import java.awt.Color;

public class Test {
    public static void main (String []args){
        StdDraw.setPenColor(Color.ORANGE);
        StdDraw.setPenRadius(0.1);
        StdOut.print("enter side length: ");
        double a = StdIn.readDouble();
        double n = (a/2);
        double h = (Math.pow(3, 0.5)/2) * a; //height of triangle
        StdDraw.line(0,0,a,0);
        StdDraw.line(a,0,n,h);
        StdDraw.line(n,h,0,0);
        /*StdOut.print("Enter number: ");
        int n = StdIn.readInt();
        StdOut.println ("you entered: " + n); */
    }
}
