import java.awt.Color;

public class Circle1 {
    public static void main (String[]args){
        StdDraw.setScale(0,2);
        StdDraw.setPenRadius(0.01);
        double radius = 0.9;

        int r = (int)(Math.random() * 255);
        int g = (int)(Math.random()*255);
        int b = (int)(Math.random() *255);

        StdDraw.setPenColor(r,g,b);
        StdDraw.filledCircle(1,1,radius);
    } 
}