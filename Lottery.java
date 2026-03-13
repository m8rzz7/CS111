public class Lottery {
    public static void main (String []args){
        int a[] = new int[args.length];
        for (int i = 0; i < a.length; i ++){
            a[i] = i + 1;
        }
        //shuffling numbers
        for (int i = 0; i < 3; i ++){
            int rand = (int)(Math.random()*a.length);
            
        }
    }
    
}
