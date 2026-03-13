import java.awt.Color;

public class DrawPoly{
    public static void main(String[] args){

        StdDraw.setPenRadius(0.02);
        StdDraw.setScale(-0.5, 1.5);
        StdDraw.setPenColor(Color.BLACK);
        double[] x = {0,1.0, 1.0};
        double[] y = {0, 0, 1.0};
        StdDraw.filledPolygon(x, y);
    }
}