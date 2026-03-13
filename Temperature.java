public class Temperature{
    public static void main (String [] args){
        double tempF = Double.parseDouble(args[0]);
        if (tempF < -459.67){
            System.out.println("ERROR: Temperature is below absolut 0 (-459.67 F).");
        }
        else {
            double tempC = (tempF-32) * (5.0/9.0);
            System.out.println(tempF + " degrees Fahrenheit is equivalent to " + tempC + " degrees Celsius.");
        }
    }
}