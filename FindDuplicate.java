import java.util.Arrays;

/*************************************************************************
 *  Compilation:  javac FindDuplicate.java
 *  Execution:    java FindDuplicate
 *
 *  @author:Marz Pino
 *
 * FindDuplicate that reads n integer arguments from the command line 
 * into an integer array of length n, where each value is between is 1 and n, 
 * and displays true if there are any duplicate values, false otherwise.
 *
 *  % java FindDuplicate 10 8 5 4 1 3 6 7 9
 *  false
 *
 *  % java FindDuplicate 4 5 2 1 2
 *  true
 *************************************************************************/

public class FindDuplicate {

    public static void main(String[] args) {
		int a[] = new int[args.length];

		for (int i = 0; i < a.length; i ++){
			a[i] = Integer.parseInt(args[i]);
		}
		Arrays.sort(a);
		boolean duplicate = false;
		for (int i = 0; i < a.length; i ++){
			for (int j = 1; j < a.length; j ++){
				if ((a[j] == a[i]) && (i != j)){
					duplicate = true;
				}
			}
		}
		System.out.println(duplicate);
	}
}
