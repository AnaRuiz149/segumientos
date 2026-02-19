import java.util.Scanner;

public class ejercicio10 {
public static final String AMARILLO = "\u001B[33m";
public static final String  RESET = "\u001B[0m";
public static void main(String[] args) {
    
    System.out.println(AMARILLO + "SISTEMA PARA CALCULAR TU NOTA FINAL" + RESET);
    Scanner teclado = new Scanner(System.in);

            System.out.print("Nota del parcial 1: ");
            double parcial = teclado.nextDouble();
            System.out.print("Nota del parcial 2: ");
            double parcial2 = teclado.nextDouble();
            System.out.print("Nota del parcial 3: ");
            double parcia3 = teclado.nextDouble();

                            double PromedioParciales = ((parcial + parcial2 + parcia3)/3);
                            double AporteParciales = PromedioParciales * 0.55;

                                    System.out.print("Nota del parcial final: ");
                            double ExamenFinal = teclado.nextDouble();
                            double AporteFinal = ExamenFinal * 0.30;

                                    System.out.print("Nota trabajo final: ");
                            double trabajoFinal = teclado.nextDouble();
                            double AporteTrabajo = trabajoFinal * 0.15;

double CalificacionFinal = AporteParciales + AporteFinal  + AporteTrabajo;
System.out.println("Su calificacion final es de: " + CalificacionFinal);
teclado.close();
            
        }



}
