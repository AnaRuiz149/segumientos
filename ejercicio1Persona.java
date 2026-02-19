public class ejercicio1Persona {
    String nombre;
    String apellido;
    String documentoIdentidad;
    int añoNacimiento;
    String paisNacimiento;
    char genero;

    public ejercicio1Persona(String nombre, String apellido, String documentoIdentidad, int añooNacimiento,
            String paisNacimiento, char genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.documentoIdentidad = documentoIdentidad;
        this.añoNacimiento = añoNacimiento;
        this.paisNacimiento = paisNacimiento;
        this.genero = genero;
    }
public void imprimirInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Documento: " + documentoIdentidad);
        System.out.println("Año de nacimiento: " + añoNacimiento);
        System.out.println("País de nacimiento: " + paisNacimiento);
        System.out.println("Género: " + genero);
       
    }










    
}
