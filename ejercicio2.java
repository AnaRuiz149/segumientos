import java.util.Scanner;

public class ejercicio2 {
public static void main(String[] args) {
    
    Scanner teclado = new Scanner((System.in));
System.out.println("¿Que edad tines señor usuario?");
int edad = teclado.nextInt();
int edadentre10años = edad + 10; 
System.out.println("Su edad dentro de 10 años sera: " + edadentre10años);
teclado.close();
}
}
