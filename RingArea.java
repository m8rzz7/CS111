public class RingArea {
    public static void main (String[]args){
        StdOut.print("enter radius1: ");
        double r1 = StdIn.readDouble();
        StdOut.print("enter radius2: ");
        double r2 = StdIn.readDouble();
        double area1 = circleArea(r1);
        double area2= circleArea(r2);
        double area = Math.abs(area1 - area2);
        StdOut.print("The area of the ring is: " + area);
    }
    public static double circleArea(double r){
        return Math.PI * r *r;
   }   
}