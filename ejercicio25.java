import java.util.Scanner;

public class ejercicio25 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
     int minutos;
        double costoBase = 0;
        double impuesto;
        double total;

        System.out.print("Ingrese la duración de la llamada en minutos: ");
        minutos = teclado.nextInt();

        // Cálculo del costo por tramos
        if (minutos <= 5) {
            costoBase = minutos * 1;
        } else if (minutos <= 8) {
            costoBase = 5 * 1 + (minutos - 5) * 0.80;
        } else if (minutos <= 10) {
            costoBase = 5 * 1 + 3 * 0.80 + (minutos - 8) * 0.70;
        } else {
            costoBase = 5 * 1 + 3 * 0.80 + 2 * 0.70 + (minutos - 10) * 0.50;
        }

        System.out.print("¿Es domingo? (si/no): ");
        String esDomingo = teclado.next();

        if (esDomingo.equalsIgnoreCase("si")) {
            impuesto = costoBase * 0.03;
        } else {
            System.out.print("Ingrese el turno (mañana/tarde): ");
            String turno = teclado.next();

            if (turno.equalsIgnoreCase("mañana")) {
                impuesto = costoBase * 0.15;
            } else {
                impuesto = costoBase * 0.10;
            }
        }

        total = costoBase + impuesto;

        System.out.println("Costo base: " + costoBase + " euros");
        System.out.println("Impuesto: " + impuesto + " euros");
        System.out.println("Total a pagar: " + total + " euros");

        teclado.close();
}


}
