/*************************************************************************
 *  Compilation:  javac LargestOfFive.java
 *  Execution:    java LargestOfFive 35 10 32 1 8
 *
 *  @author: Marz Pino
 *
 *  Takes five distinct integers as command-line arguments and prints the 
 *  largest value
 *
 *
 *  % java LargestOfFive 35 10 32 1 8
 *  35
 *
 *  Assume the inputs are 5 distinct integers.
 *  Print only the largest value, nothing else.
 *
 *************************************************************************/

public class LargestOfFive {
    public static void main (String[] args) {
        int a[] = new int [args.length];
        for (int i = 0; i < a.length; i ++){
            a[i] = Integer.parseInt(args[i]);
        }
        int max = a[0];
        for (int i = 0; i < args.length; i ++){
            if (a[i] > max){
                max = a[i];
            }
        }
        System.out.println(max);
    }
}