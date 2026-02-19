import java.util.Scanner;

public class ejercicio14 {
public static final String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


System.out.println("Ingrese el primero numero ");
double numero1 = teclado.nextDouble();

System.out.println("Ingrese el segundo numero");
double numero2 = teclado.nextDouble();

if (numero1 > numero2) {
    System.out.println("El primer numero es mayor que el segundo");
} else {
    System.out.println("El primer numero no es mayor que el segundo");
    
}
teclado.close();
    }

}
