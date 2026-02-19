import java.util.Scanner;

public class ejercicio3 {
    public static final String RESET = "\u001B[0m";
    public static final String BLUE = "\u001B[34m";
    public static void main(String[] args) {
    
Scanner teclado = new Scanner(System.in);
System.out.println(BLUE + "SISTEMA PARA HALLAR EL PERIMETRO Y EL AREA DE UN RECTANGULO" + RESET);
System.out.println("1. Hallar el perimetro");
System.out.println("2. Hallar el area");
int opcion = teclado.nextInt();







switch (opcion) {
    case 1:
        
System.out.println("Ingrese el valor del lado 1: ");
double lado1 = teclado.nextDouble();
System.out.println("Ingrese el valor del aldo 2: ");
double lado2 = teclado.nextDouble();
System.out.println("Ingrese el valor del lado 3: ");
double lado3 = teclado.nextDouble();
System.out.println("Ingrese el valor del lado 4: ");
double lado4 = teclado.nextDouble();
        double perimetro = lado1+lado2+ lado3+lado4;
        System.out.println("La medida del perimetro de su rectagulo es de : " + perimetro);
        break;
case 2:
    System.out.println("ingrese el valor de la base: ");
double base = teclado.nextDouble();
System.out.println("Ingrese el valor de la altura: ");
double altura = teclado.nextDouble();
double area = base*altura;
System.out.println("La media del area de su triangulo es" + area);
break; 
    default:
        System.out.println("OPCION NO VALIDA");
break;
}

teclado.close();
}
}
