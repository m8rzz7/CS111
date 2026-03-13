public class SumFor {
    public static void main (String[] args){
        int a[] = new int [args.length];
        for (int i = 0; i < a.length; i ++){
            a[i]= Integer.parseInt(args[i]);
        }

        int sum = 0;
        for (int i = 0; i < a.length; i ++){
            sum += a[i];
        }
        System.out.println(sum);   
    }
}