public class Point{
    private double x;
    private double y;
    //default constructor
    public Point(){
        this.x = 0;
        this.y = 0;
    }

    public Point(double xValue,double yValue){
        this.x = xValue;
        this.y = yValue;
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public String toString(){
        String s = "(" + x + "," + y +")";
        return s;
    }

    public boolean equals(Object obj){
        if(!(obj instanceof Point)){
            return false;
        }
        Point other = (Point)obj;
        return this.x == other.x && this.y == other.y;
    }

    public double findDistanceFromOrigin(){
        double result = Math.sqrt(this.x*this.x + this.y*this.y);
        return result;
    }

    public Point findMidPoint (Point pt){
        double midX = (this.x + pt.x)/2;
        double midY = (this.y +pt.y)/2;
        Point midPoint = new Point (midX, midY);
        return midPoint;
    }

    public double findDistanceBetween (Point pt){
        double xDiff = (this.x - pt.x);
        double yDiff = (this.y - pt.y);
        double result = Math.sqrt(xDiff*xDiff + yDiff * yDiff);
        return result;
    }
    public double findSlope(Point pt){
        double xDiff = this.x - pt.x;
        double yDiff = this.y - pt.y;
        double slope = yDiff/xDiff;
        return slope;
    }
}