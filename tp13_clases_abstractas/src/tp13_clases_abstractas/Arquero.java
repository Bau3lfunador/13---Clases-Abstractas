package tp13_clases_abstractas;

public class Arquero extends Jugador {

    private double efectividad;

    public Arquero(String nombre, double velocidad, double potencia) {
        super(nombre, velocidad, potencia);
        efectividad = 0.5;
    }

    @Override
    public double indiceDefensa() {
        return efectividad;
    }

    @Override
    public double indiceAtaque() {
        return 0.1 * velocidad * potencia;
    }

    @Override
    public String toString() {
        return "Arquero - " + nombre;
    }
}