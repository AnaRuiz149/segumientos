import java.util.Scanner;

public class ejercicio16 {

    public static final String VERDE = "\u001B[32m";
    public static final String RESET = "\u001B[0m";

public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);

System.out.println(VERDE + "SISTEMA PARA IDENTIFICAR SI UN NUMERO EN PAR O IMPAR" + RESET);
System.out.println("ingrese el numero");
int numero = teclado.nextInt();

if (numero % 2 == 0) {
    System.out.println("El numero es par");
} else {
    System.out.println("El numero no es par");
}
    teclado.close();
}

}
