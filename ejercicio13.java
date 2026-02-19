import java.util.Scanner;

public class ejercicio13 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
            double distancia;
        double velocidadLenta;
        double velocidadRapida;
        double tiempoHoras;
        double tiempoMinutos;

        System.out.print("Ingrese la distancia entre los vehículos (km): ");
        distancia = teclado.nextDouble();

        System.out.print("Ingrese la velocidad del vehículo que va adelante (km/h): ");
        velocidadLenta = teclado.nextDouble();

        System.out.print("Ingrese la velocidad del vehículo que va detrás (km/h): ");
        velocidadRapida = teclado.nextDouble();

        if (velocidadRapida <= velocidadLenta) {
            System.out.println("El vehículo de atrás debe ser más rápido para alcanzarlo.");
        } else {
            tiempoHoras = distancia / (velocidadRapida - velocidadLenta);
            tiempoMinutos = tiempoHoras * 60;

            System.out.println("El vehículo rápido alcanzará al otro en " + tiempoMinutos + " minutos.");
        }

        teclado.close();




    
}


}
