public class GuessingGame {
    public static void main (String[]args){
        int i = (int)(Math.random()*1000);
        //StdOut.println(i);
        StdOut.print("Enter a number between 1 to 1,000: ");
        int guess = StdIn.readInt();
        if ((guess < 1)||(guess > 1000)){
            StdOut.println("Error: Invalid Input");
        }
        else {
            int tries = 1;
            while ((guess != i) && (guess < 1000) && (guess > 0)){
                if (guess > i){
                    StdOut.println("Guess too high");
                    StdOut.println();
                }
                if (guess < i){
                    StdOut.println("Guess too low");
                    StdOut.println();
                }
                StdOut.print("Guess again: ");   
                guess = StdIn.readInt(); 
                if ((guess < 1)||(guess > 1000)){
                    StdOut.println("Error: Invalid Input");
                    StdOut.println();
                }
                tries ++;
            }
            if (guess == i){
                StdOut.println("You Win! It took " + tries + " tries.");
            }
        }
    }
}
