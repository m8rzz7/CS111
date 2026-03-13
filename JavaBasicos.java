public class JavaBasicos {
    public static void main (String[] args){
        //el tipo de char
        char ch = 'A';
        StdOut.print("ch = ");
        StdOut.println(ch); 
        StdOut.println();

        //concatenación con tipo char
        StdOut.println("La carácter de ch es " + ch +"."); //habrá errores en la pantalla de salida (terminal) por los accentos
        StdOut.print("ch + ch no es igual a " + ch +  " + " + ch +". El valor en realidad es " + (ch+ch));
        StdOut.println();

        int charIntSuma = ch + ch;
        StdOut.println("ch + ch = " + charIntSuma + ", porque esto representa la suma del valor numérico de ch más ch.");
        StdOut.println();

        int charInt = charIntSuma/2;
        StdOut.println("El valor numérico de ch es " + charInt +", porque es la mitad de la suma de ch más ch.");
        
        StdOut.println();
        StdOut.println();
        //concatenación y valores numériocs
        int x = 1;
        double y = 3.0;
        StdOut.println(x +y);
        StdOut.println("x + y");
        StdOut.println(x + " + "+ y);
        StdOut.println("x = "+ x);
        StdOut.println("y = "+ y);
    }
    
}
