import java.awt.Color;

public class DrawPoly2{
    public static void main(String[] args){
        StdDraw.setScale(-0.5, 1.5);
        StdDraw.setPenColor(StdDraw.LIGHT_GRAY);
        StdDraw.filledSquare(0.5, 0.5, 1);

        double[] x = {0.0,1.0, 1.0 };
        double[] y = {0, 0, 1.0};
        StdDraw.setPenRadius(0.02);
        StdDraw.setScale(-0.5, 1.5);
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledPolygon(x, y);
        StdDraw.pause(2000);

        StdDraw.setPenColor(StdDraw.LIGHT_GRAY);
        StdDraw.filledSquare(0.5, 0.5, 1);
        double[] x1 = {0,1.0, 1.0, 0};
        double[] y1 = {0, 0, 1.0, 1.0};
        StdDraw.setPenRadius(0.02);
        StdDraw.setScale(-0.5, 1.5);
        StdDraw.setPenColor(Color.RED);
        StdDraw.polygon(x1, y1);
    }
}