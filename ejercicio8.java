import java.util.Scanner;

public class ejercicio8 {

public static final  String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";
 
public static void main(String[] args) {
    System.out.println(AMARILLO + "PROGRAMA DEL SUELDO BASE" + RESET);
    Scanner teclado = new Scanner(System.in);

    System.out.println("Ingrese su sueldo base");
    double SueldoBase = teclado.nextDouble();

    System.out.println("Ingrese el valor de la venta 1");
    double venta1 = teclado.nextDouble();

    System.out.println("Ingrese el valor de la venta 2 ");
    double venta2 = teclado.nextDouble();

    System.out.println("Ingrese el valor de la venta 3 ");
    double venta3 = teclado.nextDouble();

            double ComisionVenta1 = venta1 * (0.10);
            
            double ComisionVenta2 = venta2 * (0.10);
        
            double ComisionVenta3 = venta3 * (0.10);

            double ComisionTotal = ComisionVenta1 + ComisionVenta2 + ComisionVenta3;

            double SueldoTotal = SueldoBase + ComisionTotal;
            System.out.println("Su comisión es de: " + ComisionTotal);
            System.out.println("Total recibido en el mes: " + SueldoTotal);
//Volver a guardar el commit en git, no aparece el commit de este ejercicio

teclado.close();
}




}
