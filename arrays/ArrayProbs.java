package arrays;
public class ArrayProbs {
    public static void main (String[]args){
       int a[] = new int [args.length];
       //fills the array
       for (int i = 0; i < a.length; i ++){
           a[i]= Integer.parseInt(args[i]);
       }
       printArray(a);
    
       // print the array in reverse order
       System.out.print("In reverse: ");
       for (int i = a.length - 1; i >= 0; i --){
           System.out.print(a[i] + " ");
       }
       System.out.println();

       //array has at least one element
       int max = a[0];
       int min = a[0];
       for (int i = 0; i < a.length; i ++){
           if (a[i] > max){
               max = a[i];
           }
           if (a[i] < min){
               min = a[i];
           }
       }

       System.out.println("The largest value is: " + max);
       System.out.println("The smallest value is: " + min);

       int sum = 0;
       for (int i = 0; i < a.length; i ++){
           sum += a[i];
       }
       double average = (double) sum / a.length;
       System.out.println("The average is: " + average);
       
       sum = sum - max -min;
       double average2 = sum / (a.length - 2);
       System.out.println("The special average is: " + average2);

       //search for 0
       for (int elt : a) {
           if (elt == 0){
               System.out.println("Zero found");
           }
       }
       /*
       for (int i = 0; i < a.length; i ++){
           if (a[i] == 0){
               System.out.println("0 found in new postion " + i);
           }
       }
       */

       boolean found = false;
       for (int i = 0; i < a.length; i ++){
        if (a[i] == 0){
            System.out.println("0 found in postion " + i);
            found = true;
            break;
            }
        }
        if (!found) System.out.println("Not found: " + -1);
    }
    //traverses array
    public static void printArray(int[] arr){
        for (int i = 0; i < arr.length; i ++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void printArray2 (int[] arr){
        for (int elt : arr){
            System.out.print(elt + " ");
        }
        System.out.println();
    }
}
