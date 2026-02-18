import java.util.Scanner;

public class ejercicio24 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
System.out.print("Ingrese el nuemero de alumnos: ");
int alumnos = teclado.nextInt();

double PagoAlumno = 0;
double PagoCompany = 0;

if (alumnos >= 100) {
    PagoAlumno = 65;
    PagoCompany = alumnos * PagoAlumno;
}

if (alumnos >= 50 && alumnos < 100) {
    PagoAlumno = 70;
    PagoCompany = alumnos * PagoAlumno;
}

if (alumnos >= 30 && alumnos > 50) {
    PagoAlumno = 95;
    PagoCompany = alumnos * PagoAlumno;
}

if (alumnos < 30) {
    PagoCompany = 4000;
    PagoAlumno = PagoCompany / alumnos;
}

    System.out.println("Pago por cada alumno " + PagoAlumno + " euros");
    System.out.println("Pago a la compañia: " + PagoCompany + " euros ");

teclado.close();
}


}
