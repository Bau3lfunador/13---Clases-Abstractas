package tp13_clases_abstractas;
public class Main {

    public static void main(String[] args) {

        CuentaBancaria c1 = new CuentaCorriente("Juan", 5000);
        CuentaBancaria c2 = new CajaAhorro("Ana");
        CuentaBancaria c3 = new CuentaUniversitaria("Pedro");

        c1.depositar(2000);
        c2.depositar(3000);
        c3.depositar(1500);

        System.out.println(c1.extraer(6000));
        System.out.println(c2.extraer(1000));
        System.out.println(c3.extraer(1200));

        System.out.println("Saldo Cuenta Corriente: " + c1.getSaldo());
        System.out.println("Saldo Caja Ahorro: " + c2.getSaldo());
        System.out.println("Saldo Cuenta Universitaria: " + c3.getSaldo());
    }
}