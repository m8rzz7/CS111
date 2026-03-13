import java.awt.Color;
/*
https://www.quora.com/How-can-you-find-the-coordinates-in-a-hexagon
*/

public class DrawPoly3{
    public static void main(String[] args){
        StdDraw.setScale(-5, 5);
        double a = 4.0;
        double bx = a/2;
        double by = a * Math.sqrt(3)/2;
        double cx = -a/2;
        double cy = a * Math.sqrt(3)/2;
        double[] x = {a,bx, cx, -a, cx,bx};
        double[] y = {0,by, cy, 0, -cy, -by};
        StdDraw.setPenRadius(0.02);
        StdDraw.setPenColor(Color.RED);
        StdDraw.polygon(x, y);
    }
}