import java.util.Scanner;

public class ejercicio7 {

    public static final String VERDE = "\u001B[32m";
    public static final String RESET= "\u001B[0m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

    System.out.println(VERDE+ "SISTEMAS PARA CALCULAR LA MEDIA DE 3 NUMEROS" + RESET);
    System.out.print("Ingresa el primer numero: ");
    double numero1 = teclado.nextDouble();
    System.out.print("Ingrese el segundo numero: ");
    double numero2 = teclado.nextDouble();
    System.out.print("Ingrese el tercer numero: ");
    double numero3= teclado.nextDouble();

double media = ((numero1+numero2+numero3)/3);

System.out.println("La media de  los tres numero es: " + media);
teclado.close();
}
}
