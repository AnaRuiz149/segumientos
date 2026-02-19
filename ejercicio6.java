import java.util.Scanner;

public class ejercicio6 {

public static final String VERDE = "\u001B[32m";
public static final String RESET = "\u001B[0m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

    System.out.println(VERDE + "SISTEMA PARA PASAR DE FAHRENHEIT A CELSIUS" + RESET);

    System.out.print("Ingresa los grados en  Fahrenheit: ");
    double  GradosFahrenheit = teclado.nextDouble();

    double GradosCelsius = (GradosFahrenheit - 32) * 5.0/9.0;
    System.out.print("Los grados celsius son: " + GradosCelsius);




teclado.close();
}


}
