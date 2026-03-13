package arrays;
public class Array2D {
    public static void main (String [] args){
        int [][] arr2D = {{56,78,67},{79,92,83},{90,89,79},{51,67,84}};
        System.out.println("\tStud1\tStud2\tStud3");
        for (int row = 0; row < arr2D.length; row ++){
            System.out.print("Exam" + (row +1) + "\t");
            for (int col = 0; col < arr2D[row].length; col ++){
                System.out.print(arr2D[row][col] + "\t");
            }
            System.out.println();
        }
        // finding exam average 
        double [] examAvgs = new double [arr2D.length];
        for (int row = 0; row < arr2D.length; row ++){
            double sum = 0;
            for (int col = 0; col < arr2D[row].length; col ++){
                sum += arr2D[row][col];
            }
            //finding avg of one row 
            examAvgs [row] = sum / arr2D[row].length;
        }
        System.out.println("Exam Averages: ");
        for (int i = 0; i < examAvgs.length; i ++){
            System.out.print(examAvgs[i] + "\t");
        }
        System.out.println();

        //finding student averages
        double [] studentAvgs = new double [arr2D[0].length];
        for (int col = 0; col < arr2D[0].length; col++){
            double sum = 0;
            for (int row = 0; row < arr2D.length; row ++){
                sum += arr2D[row][col];
            }
            studentAvgs[col] = sum / arr2D.length;
        }
        System.out.println("Student Averages: "); 
        for (double elt : studentAvgs){
            System.out.print(elt + "\t");
        }
        System.out.println();
    }
}
