import java.util.Scanner;

public class ejercicio31 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

 int numeroInicial;
        int numeroFinal;

        System.out.print("Ingrese el número inicial: ");
        numeroInicial = teclado.nextInt();

        System.out.print("Ingrese el número final: ");
        numeroFinal = teclado.nextInt();

        // Si el inicial es mayor
        if (numeroInicial > numeroFinal) {
            int numeroAuxiliar = numeroInicial;
            numeroInicial = numeroFinal;
            numeroFinal = numeroAuxiliar;
        }

        System.out.println("Los números pares son:");

        for (int numeroActual = numeroInicial; numeroActual <= numeroFinal; numeroActual++) {
            if (numeroActual % 2 == 0) {
                System.out.println(numeroActual);
            }
        }

        teclado.close();









}


}
