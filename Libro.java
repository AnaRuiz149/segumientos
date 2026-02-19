public class Libro {
String titulo;
    String autor;
    int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicación: " + anioPublicacion);
        System.out.println("-------------------------");
    }

    public void modificarAnioPublicacion(int nuevoAnio) {
        anioPublicacion = nuevoAnio;
        System.out.println("Año actualizado correctamente.");
    }

    public static void main(String[] args) {

        Libro libro1 = new Libro("Cien años de soledad", "Gabriel Garcia Marquez", 1967);
        Libro libro2 = new Libro("El principito", "Antoine de Saint-Exupery", 1943);

        System.out.println("Información original:");
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();

        System.out.println("Modificando año del libro 1...\n");
        libro1.modificarAnioPublicacion(1970);

        System.out.println("Información actualizada:");
        libro1.mostrarInformacion();
    }
}
