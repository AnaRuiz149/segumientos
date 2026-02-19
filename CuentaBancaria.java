
public class CuentaBancaria{
String numeroCuenta;
    String nombreTitular;
    double saldo;

    // Constructor
    public CuentaBancaria(String numeroCuenta, String nombreTitular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = nombreTitular;
        this.saldo = saldoInicial;
    }

    // Consignar dinero
    public void consignarDinero(double valorConsignacion) {
        saldo = saldo + valorConsignacion;
        System.out.println("Consignación realizada. Nuevo saldo: " + saldo);
    }

    // Retirar dinero
    public void retirarDinero(double valorRetiro) {
        if (valorRetiro <= saldo) {
            saldo = saldo - valorRetiro;
            System.out.println("Retiro realizado. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    // Consultar saldo
    public void consultarSaldo() {
        System.out.println("Saldo actual: " + saldo);
    }

    // Método principal
    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria(
                "001234",
                "Sofia Ruiz",
                500000
        );

        cuenta1.consultarSaldo();
        cuenta1.consignarDinero(200000);
        cuenta1.retirarDinero(100000);
        cuenta1.consultarSaldo();
    }

}