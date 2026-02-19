public class Rectangulo {


 double ancho;
    double alto;

    // Constructor
    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    // Método área
    public double calcularArea() {
        return ancho * alto;
    }

    // Método perímetro
    public double calcularPerimetro() {
        return 2 * (ancho + alto);
    }

    public static void main(String[] args) {

        Rectangulo rectangulo1 = new Rectangulo(5, 3);
        Rectangulo rectangulo2 = new Rectangulo(10, 4);

        System.out.println("Rectángulo 1");
        System.out.println("Área: " + rectangulo1.calcularArea());
        System.out.println("Perímetro: " + rectangulo1.calcularPerimetro());

        System.out.println();

        System.out.println("Rectángulo 2");
        System.out.println("Área: " + rectangulo2.calcularArea());
        System.out.println("Perímetro: " + rectangulo2.calcularPerimetro());
    }
}