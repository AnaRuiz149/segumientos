import java.util.Scanner;

public class ejercicio15 {

public static void main(String[] args) {
    
Scanner teclado = new Scanner(System.in);

System.out.println("ingrese el numero");
double numero = teclado.nextDouble();

if (numero > 0) {
    System.out.println("El numero es positivo");
} else if (numero < 0 ) {
    System.out.println("El numero en negativo");
} else { 
    System.out.println("El numero es 0");
}


teclado.close();

}



}
