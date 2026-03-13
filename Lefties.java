public class Lefties {
    public static void main (String[]args){
        int countTrials = 0;
        for (int trials = 1; trials <= 100; trials ++){
            int countLefties = 0;
            for (int people = 1; people <= 20; people ++){
                int leftHanded = (int)(Math.random() * 10 +1);
                if (leftHanded == 7){
                    countLefties ++;    //7 means left handed 
                }
            }
            if (countLefties >= 2){
                countTrials = countTrials +1;
            }
        }
        System.out.println("Number of trials: " + countTrials);
    }
}
