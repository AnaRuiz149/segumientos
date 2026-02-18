import java.util.Scanner;

public class ejercicio28 {
 public static final String RESET = "\u001B[0m";
    public static final String BLUE = "\u001B[34m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

int numeroSecreto = (int)(Math.random() * 100) + 1;

int intentos= 10;
int intentosUsados = 0;
boolean acertado = false;

System.out.println("Divina el numero del 1 al 100");

while (intentosUsados < intentos && !acertado) {
    
System.out.print(BLUE+ "Ingrese un nuemrero: " + RESET);
int usuarioNumero = teclado.nextInt();
intentosUsados = intentosUsados + 1;
 if (usuarioNumero == numeroSecreto) {
    acertado = true;
System.out.println("El numero el correcto!");
System.out.println("Lo lograste en el intento " + intentosUsados);
 } else if (usuarioNumero < numeroSecreto) {
    System.out.println("El numero secreto es mayor");

 }
else {
    System.out.println("El numero es" + BLUE+ " menor" + RESET);
}

if (!acertado) {
    int intentosRestantes = intentos - intentosUsados;
    System.out.println("Te quedan " + intentosRestantes + " intentos");
System.out.println();

}




}


if (!acertado) {
    System.out.println("Se acabaron los intentos");

    System.out.println("El numero era: " + numeroSecreto);
}
teclado.close();
}



}
