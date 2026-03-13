import java.awt.Color;

public class Square2 {
    public static void main (String [] args){
        StdDraw.setScale(0,2);
        StdDraw.setPenRadius(0.02);
        double halfLength = 0.25; //half the length of a side
        double x = 0.5;
        double y = 1.5;
        for (int i = 0; i < 5; i++){
            int r = (int)(Math.random() * 255);
            int g = (int)(Math.random()*255);
            int b = (int)(Math.random() *255);
            StdDraw.setPenColor(r,g,b);
            StdDraw.square(x,y,halfLength); 
            x += halfLength;
            y -= halfLength;
        }     
    }
    
}
