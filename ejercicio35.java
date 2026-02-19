import java.util.Scanner;

public class ejercicio35 {
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

int cantidadTrabajadores;
        double horasTrabajadas;
        double pagoPorHora;
        double sueldoSemanal;
        double totalPagadoEmpresa = 0;

        System.out.print("Ingrese la cantidad de trabajadores: ");
        cantidadTrabajadores = teclado.nextInt();

        for (int indiceTrabajador = 1; indiceTrabajador <= cantidadTrabajadores; indiceTrabajador++) {

            System.out.println("\nTrabajador " + indiceTrabajador);

            System.out.print("Ingrese horas trabajadas: ");
            horasTrabajadas = teclado.nextDouble();

            System.out.print("Ingrese pago por hora: ");
            pagoPorHora = teclado.nextDouble();

            sueldoSemanal = horasTrabajadas * pagoPorHora;

            System.out.println("Sueldo semanal: " + sueldoSemanal);

            totalPagadoEmpresa = totalPagadoEmpresa + sueldoSemanal;
        }

        System.out.println("\nTotal pagado por la empresa: " + totalPagadoEmpresa);

        teclado.close();
    }
}


