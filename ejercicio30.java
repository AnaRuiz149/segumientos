import java.util.Scanner;

public class ejercicio30 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

int cantidad;
int numero;

int positivos = 0;
int negativos = 0;
int cero = 0;

System.out.print("Ingrese la cantidad de numeros: ");
cantidad = teclado.nextInt();

        for (int i = 1; i <= cantidad; i++) {
System.out.println("Ingrese el nuemero " + i + ": ");

numero = teclado.nextInt();
if (numero > 0) {
        positivos = positivos+1;
} else if (numero < 0) {
        negativos = negativos+1;
} else {
        cero = cero + 1;
        
        }

}

        System.out.println("Mayores que 0: " + positivos);
 
        System.out.println("Menores que 0: " + negativos);
        System.out.println("Iguales a 0: " + cero);

        teclado.close();

}
}