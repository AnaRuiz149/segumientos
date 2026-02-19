import java.util.Scanner;

public class ejercicio5 {

    public static final  String ROJO = "\u001B[31m";
    public static final  String RESET = "\u001B[0m";
    public static final String AMARILLO = "\u001B[33m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

System.out.println("Ingresa el numero 1 ");
double numero1 = teclado.nextDouble();
System.out.println("Ingrese el numero 2 ");
double numero2 = teclado.nextDouble();

System.out.println(AMARILLO + "MENU DE OPERACIONES" + RESET);
System.out.println("1. Suma");
System.out.println("2. Resta");
System.out.println("3. Multiplicacion");
System.out.println("4. Division");
System.out.println("5. Todas las anteriores");

int opcion = teclado.nextInt();

switch (opcion) {

    
    case 1:
        double suma;
        suma = numero1 + numero2;
        System.out.println("El resultado de la suma es: " + suma);

        break;

                case 2:
                double resta;
                resta = numero1 - numero2;
                System.out.println("El resultado de la resta es: " + resta);

                    break;

                        case 3:
                        double  multiplicacion;
                        multiplicacion = numero1*numero2;
                        System.out.println("El resultado de la multiplicacion es: " + multiplicacion);    
                        
                        break;

        case 4:  
        if (numero2 == 0) {
            System.out.println(ROJO + "NO SE PUEDE DIVIDIR ENTRE 0" + RESET);
        } else {
            Double division = numero1 / numero2;
            System.out.println("El resultado de la division es: " + division);
        }

        break;
case 5:
suma = numero1 + numero2;
        System.out.println("El resultado de la suma es: " + suma);
resta = numero1 - numero2;
                System.out.println("El resultado de la resta es: " + resta);
multiplicacion = numero1*numero2;
                        System.out.println("El resultado de la multiplicacion es: " + multiplicacion); 
                        if (numero2 == 0) {
            System.out.println(ROJO + "NO SE PUEDE DIVIDIR ENTRE 0" + RESET);
        } else {
            Double division = numero1 / numero2;
            System.out.println("El resultado de la division es: " + division);
        }
    break;

    default:
        System.out.println("Opcion no valida");
        break;
}

teclado.close();
}
}
