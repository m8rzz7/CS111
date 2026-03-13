public class Nest1{
    public static void main (String []args){
        for (int row = 1; row <= 5; row ++) {
            for (int col = 1; col <= 4; col ++){ // row = row + 1 
                System.out.print(row*col + "\t");
            }
            System.out.println(); //goes to next line 
        }
    }
}