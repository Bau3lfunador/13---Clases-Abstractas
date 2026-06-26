package tp13_clases_abstractas;

public class CajaAhorro extends CuentaBancaria {

    private static final int MAX_EXTRACCIONES = 5;
    private int extracciones = 0;

    public CajaAhorro(String titular) {
        super(titular);
    }

    
    public boolean extraer(double monto) {
        if (extracciones < MAX_EXTRACCIONES && saldo >= monto) {
            saldo -= monto;
            extracciones++;
            return true;
        }
        return false;
    }
}