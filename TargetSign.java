import java.awt.Color;

public class TargetSign{
    public static void main (String[]args){
        StdDraw.setScale(0,2);
        StdDraw.setPenRadius(0.02);
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledSquare(1,1,1);
        double radius = 0.9;
        for (int i = 0; i < 3; i++){
            if ( i % 2 == 1){
                StdDraw.setPenColor(Color.RED);
            }
            else {
                StdDraw.setPenColor(Color.WHITE);
            }
            StdDraw.filledCircle(1,1,radius);
            radius -= 0.3;
        }
    } 
}