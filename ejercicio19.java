import java.util.Scanner;

public class ejercicio19 {
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

                System.out.println("Ingresa el numero 1");
                double numero1 = teclado.nextDouble();
                System.out.println("Ingresa el numero 2");
                double numero2 = teclado.nextDouble();
                System.out.println("Ingresa el numero 3");
                double numero3 = teclado.nextDouble();
                
         double mayor;
         double medio;
         double menor;
         

         //PROCESO PARA ENCONTRAR EL MAYOR
         if (numero1 >= numero2 && numero1 >= numero3) {
            mayor = numero1;
         } else if (numero2 >= numero1 && numero2 >= numero3) {
            mayor= numero2;
         } else {
            mayor = numero3;
         }

         //PROCESO PARA ENCONTRAR EL MENOR
         if (numero1 <= numero2 && numero1 <= numero3) {
            menor = numero1;
         } else if (numero2 <= numero1 && numero2 <= numero3) {
            menor = numero2;
         } else {
            menor = numero3;
         }

            //PROCESO PARA ENCONTRAR EL MEDIO
            if (numero1 != mayor && numero1 != menor) {
                medio= numero1;
            } else if (numero2 != mayor && numero2 != menor) {
                medio = numero2;
            } else {
                medio = numero3;

            }
System.out.println("Ordenados de mayor a menor: ");
System.out.println(mayor);
System.out.println(medio);
System.out.println(menor);








teclado.close();
}
}
