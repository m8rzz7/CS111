import java.lang.ref.Cleaner;

public class DemoOL{
   public static void main(String args[]){
	/* I am passing float value as a second argument but
	 * it got promoted to the type double, because there
	 * wasn't any method having arg list as (int, float)
	 */
	 disp(100, 20.67);
    disp(100, 20.67, 2.3);
    disp(100.3, 20);
    disp(100, 20);
    disp(10, 20, 3);

   }
   public static void disp(int a, double b){
	System.out.println("Method A");
   }
   public static void disp(int a, double b, double c){
	System.out.println("Method B");
   }
   public static void disp(double a, int b){
	System.out.println("Method C");
   }
   //comment this method out.
   public static void disp(int a, int b){
	System.out.println("Method D");
   }   




}