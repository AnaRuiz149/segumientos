import java.util.Scanner;

public class ejercicio21 {

public static final String AMARIILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";
public static final String VERDE = "\u001B[32m";
public static final String ROJO = "\u001B[31m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
                      System.out.println(AMARIILLO + "SISTEMA PARA IDENTIFICAR SI UN AÑO ES BISIESTO" + RESET);

            System.out.print("Igrese el año: ");
int año = teclado.nextInt();

if (año % 400 == 0) {
    System.out.println(VERDE + "El año es bisiesto" + RESET);
} else if (año % 4 == 0 && año % 100 != 0 ) {
    System.out.println(VERDE + " El año es bisiesto" + RESET);
} else {
    System.out.println(ROJO + " El año no es bisiesto" + RESET);
}

teclado.close();
}


}
