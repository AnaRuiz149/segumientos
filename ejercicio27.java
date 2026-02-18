import java.util.Scanner;



public class ejercicio27 {
public static final String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";

public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);

System.out.println(AMARILLO+ "SISTEMA PARA DESARROLLAR EL FACTORIAL DE UN NUMERO" + RESET);
System.out.println("Ingresa el número:");
int numero = teclado.nextInt();


int resultado = 1;


 for (int i = 1; i <= numero; i++) {
            resultado =  resultado * i;
        }

System.out.println("El facorial del numero " + numero + " es: " + resultado);

teclado.close();

}



}
