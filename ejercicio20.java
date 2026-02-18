import java.util.Scanner;

public class ejercicio20 {
public static final String AMARILLO = "\u001B[33m"; 
public static final String RESET = "\u001B[0m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

            System.out.println(AMARILLO + "SISTEMA PARA IDENTIFICAR QUE TIPO DE TRINAGULO ES" + RESET);
                                System.out.println("Ingrese el lado A");
                                double ladoA = teclado. nextDouble();
                                System.out.println("Ingrese el lado B");
                                double ladoB = teclado.nextDouble();
                                System.out.println("Ingrese el lado C");
                                double ladoC = teclado.nextDouble();

            //SUPONER QUE ALGUIEN ES MAYOR
             double mayor = ladoA;
             double x = ladoB;
             double y = ladoC;
if (ladoB > mayor) {
    mayor = ladoB;
    x = ladoA;
    y = ladoC;
}

if (ladoC > mayor) {
    mayor = ladoC;
    x = ladoA;
    y = ladoB;
}


//Pitagoras 
if (Math.pow(mayor, 2) == Math.pow(x, 2) + Math.pow(y, 2)) {
    System.out.println("Es un triangulo Rectangulo");

    //Equilatero
} else if (ladoA == ladoB && ladoB == ladoC) {
    System.out.println("Es un triangulo  equilatero");

    //isosceles
} else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
    System.out.println("Es un triangulo isosceles");

    //Escaleno
} else {
    System.out.println("Es un triangulo escaleno");
}













teclado.close();
}

}
