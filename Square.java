import java.awt.Color;

public class Square {
    public static void main (String [] args){
        StdDraw.setScale(0,2);
        StdDraw.setPenRadius(0.02);
        double halfLength = 0.7; //half the length of a side
        for (int i = 0; i < 5; i++){
            int r = (int)(Math.random() * 255);
            int g = (int)(Math.random()*255);
            int b = (int)(Math.random() *255);
            StdDraw.setPenColor(r,g,b);
            StdDraw.filledSquare(1,1,halfLength); 
            halfLength -= 0.15;
        }     
    }
    
}
