public class Shifts {
    public static void main (String []args){
        int a[] = new int [args.length];
        for (int i = 0; i < a.length; i ++){
            a[i]= Integer.parseInt(args[i]);
        }
        for (int i = a.length; i >= 1; i --){
            a[i] = a[i-1];
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
    
}
