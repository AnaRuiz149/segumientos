import java.util.Scanner;

public class ejercicio22 {




    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("SISTEMA PARA INDICAR CUANTOS DIAS TIENE EL MES");

        System.out.print("Ingrese el mes: ");
String  mes = teclado.nextLine().toLowerCase();

switch (mes) {
                            case "enero":
                            case "marzo":
                            case "mayo":
                            case "julio":
                            case "agosto":
                            case "octubre":
                            case "diciembre":
                                
        System.out.println("El año tiene 31 dias");
        break;

                            case "abril":
                            case "junio":
                            case "septiembre":
                            case "noviembre":
        System.out.println("El mes tiene 30 dias");
        break;

        case "febrero":

        System.out.println("El mes tiene 28 dias");
            break;

    default:

    System.out.println("Mes invalido");
        break;
}
teclado.close();

    }
}
