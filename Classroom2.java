public class Classroom2{
  /*
   * A seating chart is a 2D rectangular array of Strings.
   * The size of the array is determined by user input
   * PRECONDITION:  neither dimension (rows or columns) is greater than 5; rows * cols <= 20
   * INPUT: rows cols names separated by spaces
   */
  public static void main ( String[] args ) {
    int numRows = Integer.parseInt(args[0]); //input by user
    int numCols = Integer.parseInt(args[1]); //input by user
    String[] studentLine = new String[numRows*numCols]; //creating line of students
    String[][] room = new String[numRows][numCols];  //creating classroom
    int numStudents = studentLine.length; //for ease of reading code

    /*
    for (int count = 0; count < numStudents; count++ ) { 
        studentLine[count]= args[count+2]; //get the students into the line (1D Array)
    }
    */
    
    int index = 0;
    while (!StdIn.isEmpty() && index < numStudents){
        String s = StdIn.readString();
        studentLine[index] = s;
        index ++;
    }

    System.out.print("Students:   "); //let's see the line of students
    for(String s: studentLine){
        System.out.print(s+" ");
    }
    System.out.println();
    System.out.println();

    /**
     * get the students from the line into the classroom seats in row-major order
     */
    System.out.println("classroom");
    int  count = 0; //which element of the 1D array        
    for (int row = 0; row < room.length; row++){
        for (int col = 0; col < room[row].length; col ++){
            room[row][col] = studentLine[count];
            count++;
        }
    }
    /**
     * Print the classroom of students (2D array)
     */
    for (int row = 0; row < room.length; row++){
        for (int col = 0; col < room[row].length; col ++){
            System.out.print(room[row][col] + "\t");
        }
        System.out.println();
    }
        /** fill 1-D array column major order
         * students getting in line to leave the classroom one column at a time
         */
        count = 0;
        for (int col = 0; col < room[0].length; col ++){
            for (int row = 0; row < room.length; row++){
              studentLine[count]=room[row][col];
              count++;
            }
        }

        /**
         * Print the line of students as they leave class.
         */
        System.out.print("students leaving room by column: ");
        for (int i = 0; i < studentLine.length; i++){
                System.out.print(studentLine[i] + " ");
            }
            System.out.println();
    }
}
