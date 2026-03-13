import java.awt.Color;

public class Triangle2 {
    public static void main (String [] args){
        StdDraw.setScale(0,1);
        StdDraw.setPenRadius(0.01);
        StdDraw.setPenColor(66, 135, 245);

        double c = Math.sqrt(3.0) /2.0;
        StdDraw.line(0.0,0.0,1.0,0.0);
        StdDraw.line(1.0,0.0,0.5,c);
        StdDraw.line(0.5,c,0.0,0.0);

        StdDraw.setPenColor(Color.BLACK);
        StdDraw.point(0.5, c/3.0);
        StdDraw.text(0.5,0.5, "Hello, World!");

        StdDraw.setPenColor(255, 111, 0);
        StdDraw.line(0,c,1,c);
        StdDraw.line(1,c,0.5,0);
        StdDraw.line(0.5,0,0,c);
    }
}
