public class Binary {
    public static void main (String [] args){
        int num = Integer.parseInt(args[0]);
        //convert1(num);
        //System.out.println();
        StdOut.println(convert2(num));
    }
    /*public static void convert1(int n){
        if (n > 1){
            convert1(n/2);
        }
        System.out.print(n%2);
    }*/
    public static String convert2(int n){
        if (n == 1) 
            return "1";
        return convert2(n/2)+(n%2);
    }
}