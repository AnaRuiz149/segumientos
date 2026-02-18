import java.util.Scanner;

public class ejercicio26 {
public static final String AMARILLO = "\u001B[33m";
public static final String RESET = "\u001B[0m";

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

    System.out.println(AMARILLO + "SISTEMA DEL DIA DE LA SEMANA" + RESET);

    System.out.println("Ingrese un numero del 1 al 7 (Teniendo en cuenta que 1 es Lunes y 7 es Domingo)");
int dia = teclado.nextInt();

switch (dia) {
    case 1:
        System.out.println("El dia es Lunes");
        break;
    case 2:
        System.out.println("El dia es Martes");
        break;
    case 3:
        System.out.println("El dia es Miercoles");
    break;

    case 4:
        System.out.println("El dia es Jueves");
    break;
    case 5:
        System.out.println("El dia es Viernes");
    break;

    case 6:
        System.out.println("El dia es Sabado");
    break;

    case 7:
        System.out.println("El dia es Domingo");
    break;
    default:

System.out.println("Numero incorrecto");    
        break;
}
teclado.close();
}


}
