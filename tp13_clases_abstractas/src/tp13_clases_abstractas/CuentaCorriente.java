package tp13_clases_abstractas;

public class CuentaCorriente extends CuentaBancaria {

    private double descubierto;

    public CuentaCorriente(String titular) {
        this(titular, 0);
    }

    public CuentaCorriente(String titular, double descubierto) {
        super(titular);
        this.descubierto = descubierto;
    }

    public void setDescubierto(double descubierto) {
        this.descubierto = descubierto;
    }

  
    public boolean extraer(double monto) {
        if (saldo + descubierto >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}