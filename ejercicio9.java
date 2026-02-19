import java.util.Scanner;

public class ejercicio9 {
public static final String VERDE = "\u001B[32m";
public static final String RESET = "\u001B[0m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
System.out.println(VERDE + " SISTEMA PARA DESCONTAR EL 15%" + RESET);

System.out.println("Cual es el total de su compra? ");
 double compra = teclado.nextDouble();
double DescuentoCompra = compra * 0.15;
double TotalCompra = compra - DescuentoCompra;

System.out.println("El total a pagar es: " + TotalCompra);
System.out.println("El descuento es de: " + DescuentoCompra);

//Algun cambio para que git detecte y pueda hacer el commit
teclado.close();
}
 
}
