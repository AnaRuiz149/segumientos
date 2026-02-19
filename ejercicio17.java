import java.security.DrbgParameters.Reseed;
import java.util.Scanner;

public class ejercicio17 {

    public static final String VERDE = "\u001B[32m";
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

    System.out.println(VERDE +"PROGRAMA PARA INGRESAR A UN SISTEMA" + RESET);

            System.out.println(ROJO + "******Creación de usuario y contraseña*******" + RESET);

    System.out.println("Ingrese nueva contraseña");
    String ClaveGuardada = teclado.nextLine();
    System.out.println("Ingrese nuevo usuario");
    String UsuarioGuardado = teclado.nextLine();

            System.out.println(ROJO + "INICIO DE SESIÓN" + RESET);

    System.out.print("Ingrese su contraseña: ");
    String contraseña = teclado.nextLine();
    System.out.print("Ingrese su usuario: ");
    String usuario = teclado.nextLine();

    if (contraseña.equals(ClaveGuardada) && usuario.equals(UsuarioGuardado)) {
        System.out.println("Puedes ingresar al sistema!");
    } else{
        System.out.println("ERROR: usuario o contraseña incorrecto");
    }
teclado.close();
}



}
