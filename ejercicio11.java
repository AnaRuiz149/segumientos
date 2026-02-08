import java.util.Scanner;

public class ejercicio11 {
    public static void main(String[] args) {
        System.out.println("SISTEMA PARA HALLAR LA DISTANCIA ENTRE DOS PUNTOS");
Scanner teclado = new Scanner(System.in);

System.out.print("Ingrese X1: ");
double x1 = teclado.nextDouble();
System.out.print("Ingrese Y1: ");
Double y1 = teclado.nextDouble();

System.out.print("Ingrese X2: ");
double x2 = teclado.nextDouble();
System.out.print("Ingrese Y2: ");
double y2 = teclado.nextDouble();

double distancia = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2-y1, 2));
System.out.println("La distancia entre sus dos punto es: " + distancia);
teclado.close();

    }

}
