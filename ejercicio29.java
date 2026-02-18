import java.util.Scanner;

public class ejercicio29 {
    c static final String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

System.out.println(AMARILLO + "===SISTEMA PARA IDENTIFICAR 0 Y HALLAR LA MEDIA Y LA SUMA===");

double suma = 0;
int contador = 0;
double numero;




do {
    numero = teclado.nextDouble();
    if ( numero != 0) {
        suma = numero + suma;
        contador = contador + 1;

    }
    
    
} while (numero != 0);

if (contador > 0) {
     double media = suma /contador;
     System.out.println("La suma es: " + suma);
    System.out.println("La media es: " + media);


} else { 
    System.out.println("No ingresaste numeros");
}



teclado.close();

 }

}
