import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
   
Scanner teclado = new Scanner(System.in);
System.out.println("Hola! ¿Cual es tu nombre?");
String nombre = teclado.nextLine();
System.out.println("Hola " + nombre);
teclado.close();
    }
}

