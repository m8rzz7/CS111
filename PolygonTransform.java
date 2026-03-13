import java.awt.Color;

/*************************************************************************
 *  Compilation:  javac PolygonTransform.java
 *  Execution:    java PolygonTransform
 *
 *  @author: Marz Pino
 *
 *************************************************************************/

public class PolygonTransform {
    public static double[] copy(double[] array) {
        double [] array2 = new double [array.length];
        for (int i = 0; i < array.length; i ++){
            array2[i] = array[i];
        }
        return array2;
    }
    
    public static void scale(double[] x, double[] y, double alpha) {
        for (int i = 0; i < x.length; i ++){
            x[i] = x[i] * alpha;
            y[i] = y[i] * alpha;
        }
    }
    
    public static void translate(double[] x, double[] y, double dx, double dy) {
        for (int i = 0; i < x.length; i++){
            x[i] = x[i] + dx;
            y[i] = y[i] + dy;
        } 
    }
    
    public static void rotate(double[] x, double[] y, double theta) {
        theta *= (Math.PI)/180;
        for (int i = 0; i < x.length; i ++){
            double original = x[i];
            x[i] = (x[i]*Math.cos(theta)) - (y[i]*Math.sin(theta));
            y[i] = (y[i]*Math.cos(theta)) + (original*Math.sin(theta));
        } 
    }
    public static void main(String[] args) {
        StdDraw.setScale(-5.0, +5.0);
        StdDraw.setPenRadius(0.01); 
        double x[] = { 0, 1, 1, 0 };
        double y[] = { 0, 0, 2, 1 };

        double alpha = Double.parseDouble(args[0]);
        double dx = Double.parseDouble(args[1]);
        double dy = Double.parseDouble(args[2]);
        double theta = Double.parseDouble(args[3]);

        StdDraw.setPenColor(Color.RED);
        StdDraw.polygon(x, y);

        StdDraw.pause(1000);
        scale(x, y, alpha);
        StdDraw.setPenColor(Color.BLUE);
        StdDraw.polygon(x, y);

        StdDraw.pause(1000);
        translate(x, y, dx, dy);
        StdDraw.polygon(x, y);

        StdDraw.pause(1000);
        rotate(x, y, theta);
        StdDraw.polygon(x, y);
    }
}
