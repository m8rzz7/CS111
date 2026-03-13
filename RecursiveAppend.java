/*************************************************************************
 *  Compilation:  javac RecursiveAppend.java
 *  Execution:    java RecursiveAppend
 *
 *  @author: Marz Pino
 *
 *************************************************************************/

public class RecursiveAppend {

    // Returns the original string appended to the original string n times 
    public static String appendNTimes (String original, int n) {
        if (n == 0){
            return original;
        }
        else{
            return original + appendNTimes(original, n-1);
        }
    }
    
    public static void main (String[] args) {
        int n = Integer.parseInt(args[0]);
        String word = args[1];
        StdOut.println(appendNTimes(word, n));
    }
}
