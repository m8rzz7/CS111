public class Pay{
    public static void main(String [] args){
        double hours = Double.parseDouble(args[0]);
        double rate = Double.parseDouble(args[1]);
        if ((hours < 0) || (rate < 0) ){
            System.out.println("Error");
        }
        else {
            double totalPay = hours * rate;
            System.out.println("The total pay is: $" + totalPay);
        }
    }
}