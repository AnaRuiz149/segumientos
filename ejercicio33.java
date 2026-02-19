import java.util.Scanner;

public class ejercicio33 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double base;
        int exponente;
        double resultado = 1;

        System.out.print("Ingrese la base: ");
        base = teclado.nextDouble();

        System.out.print("Ingrese el exponente (entero positivo): ");
        exponente = teclado.nextInt();

        for (int contador = 1; contador <= exponente; contador++) {
            resultado = resultado * base;
        }

        System.out.println("Resultado: " + resultado);

        teclado.close();
    }
}
