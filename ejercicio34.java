import java.util.Scanner;

public class ejercicio34 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

 int numero;
        boolean esPrimo = true;

        System.out.print("Ingrese un número: ");
        numero = teclado.nextInt();

        if (numero <= 1) {
            esPrimo = false;
        } else {

            for (int divisor = 2; divisor < numero; divisor++) {
                if (numero % divisor == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo) {
            System.out.println("El número es primo");
        } else {
            System.out.println("El número NO es primo");
        }

        teclado.close();









}




}
