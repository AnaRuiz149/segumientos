import java.util.Scanner;

public class ejercicio4 {

public static final String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {
    System.out.println(AMARILLO + "SISTEMA PARA HALLAR LA HIPOTENUSA DE UN TRIANGULO RECTANGULO" + RESET);

Scanner teclado = new Scanner((System.in));
System.out.println("Cual es la medida del cateto 1? ");
double cateto1 = teclado.nextDouble();
System.out.println("Cual es la medida del cateto 2? ");
double cateto2 = teclado.nextDouble();

double  sumacatetos, hipotenusa; 
sumacatetos = cateto1 + cateto2;

hipotenusa = sumacatetos*2;

System.out.println("La hipotenusa de su triangulo rectangulo es: " + hipotenusa);
teclado.close();;

}
}
