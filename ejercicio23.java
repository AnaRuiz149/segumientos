import java.util.Scanner;

public class ejercicio23 {
public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.println("SISTEMA PARA INDICAR LA GANANCIA EN LA VENTA DE UVA");

                    System.out.print("Ingrese el precio incial por kilo: ");
                    double PrecioIncial = teclado.nextDouble();

                    System.out.print("Ingrese el tipo de uva (A o B: )");
                    String tipo = teclado.next().toUpperCase();

                    System.out.print("Ingrese el tamaño (1 o 2): ");
                    int tamaño = teclado.nextInt();

                    System.out.print("Ingrese la cantida de kilos: ");
                    double kilos = teclado.nextDouble();
    double ajuste = 0;

    if (tipo.equals("A")) {
        if (tamaño == 1) {
            ajuste = 0.20; 
        } else if (tamaño == 2 ) {
            ajuste = 0.30;
        }

    } else if (tipo.equals("B")) {
        if (tamaño == 1) {
            ajuste = - 0.30;
        } else if (tamaño == 2) {
            ajuste = - 0.50;
        }

    }

double PrecioFinal = PrecioIncial + ajuste;
double ganancia = PrecioFinal * kilos;

System.out.println("El precio por kilo es de: " + PrecioFinal);
System.out.println("La ganancia es de: " + ganancia);


teclado.close();


}


}
