public class myRect {
    private int width;
    private int height;

    public myRect(){
        this.width = 1;
        this.height = 1;
    }

    public myRect(int side){
        this.width = side;
        this.height = side;
    }

    public myRect(int w, int h){
        this.width = w;
        this.height = h;
    }

    public int getWidth(){
        return this.width;
    }

    public int getHeight(){
        return this.height;
    }

    public int perimeter(){
        return (2*this.height) + (2*this.width);
    }

    public int area(){
        return this.width * this.height;
    }

    public String toString(){
        return "a " + this.width + "x" + this.height + " rectangle";
    }

    public static void main(String [] args){
        StdOut.println("My Rectangle");
        myRect R1 = new myRect();
        myRect R2 = new myRect(5);
        myRect R3 = new myRect(3, 4);

        StdOut.println(R1.getWidth());
        StdOut.println(R2.area());
        StdOut.println(R3);
    }
    
}
