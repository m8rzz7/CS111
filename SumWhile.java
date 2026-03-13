public class SumWhile {
    public static void main (String[]args){
        int a[] = new int [args.length];

        int i = 0;
        while (i < a.length){
            a[i] = Integer.parseInt(args[i]);
            i ++;
        }
        i = 0;
        int sum = 0;
        while (i < a.length ){
            sum += a[i];
            i ++;
        }
        System.out.println(sum);
    }
}
