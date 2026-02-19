import java.util.Scanner;

public class ejercicio32 {
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    
        int numero;
        int multiplicador;

        System.out.print("Ingrese un número: ");
        numero = teclado.nextInt();

        System.out.println("Tabla de multiplicar del " + numero + ":");

        for (multiplicador = 1; multiplicador <= 10; multiplicador++) {
            System.out.println(numero + " x " + multiplicador + " = " + (numero * multiplicador));
        }

        teclado.close();
}










}
