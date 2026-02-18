import java.util.Scanner;

public class ejercicio18 {

public static void main(String[] args) {
    System.out.println("PROGRAMA PARA CALCULAR UNA POTENCIA ");

Scanner teclado = new Scanner(System.in);

System.out.println("Ingrese la base");
double base = teclado.nextDouble();

System.out.println("Ingrese el exponente");
int exponente = teclado.nextInt();
double resultado;
if (exponente > 0) {
    
    resultado = (Math.pow(base, exponente));
    
} else if (exponente == 0) {
    resultado = 1;
} else {
    resultado = 1 / Math.pow(base, -exponente);

}
 System.out.println("El resultado es: " + resultado);

teclado.close();

}


}
