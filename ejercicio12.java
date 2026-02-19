import java.util.Scanner;

public class ejercicio12 {

public static final String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";

public static void main(String[] args) {
System.out.println(AMARILLO + "SISTEMA DE INTERCAMBIO DE VARIABLES" + RESET);
Scanner teclado = new Scanner(System.in);

System.out.print("Ingresa el valor de A: ");
Double A = teclado.nextDouble();
System.out.print("Ingrese el valor de B: ");
Double B = teclado.nextDouble();    

double temporalmente;
temporalmente = A;

A= B;

B= temporalmente;
System.out.println("Su nuevo valor de A es: " + A);
System.out.println("Su nuevo valor de B es: " + B);

teclado.close();
}


}
