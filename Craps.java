public class Craps {
    public static void main (String []args){
        int d1 = (int) (Math.random() * 6 + 1);
        int d2 = (int) (Math.random() * 6 + 1);
        int sum1 = d1 + d2;
        System.out.println("You rolled: " + sum1);
        if (sum1 == 2 || sum1 == 3 || sum1 == 12){
           System.out.println("You LOSE!");
        }
        else if (sum1 == 7 || sum1 == 11){
            System.out.println("You WIN!");
        }
        else {
            int point = sum1;
            System.out.println("Point = " + point);
            boolean done = false;
            while (!done){
                d1 = (int) (Math.random() * 6 + 1);
                d2 = (int) (Math.random() * 6 + 1);
                int newSum = d1 + d2;
                System.out.println("You rolled: " + newSum);
                if (newSum == point){
                    System.out.println("You WIN!");
                    done = true;
                }
                if (newSum == 7){
                    System.out.println("You LOSE!");
                    done = true;
                }
            }
        }
    }
}
