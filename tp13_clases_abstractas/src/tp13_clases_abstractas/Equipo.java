package tp13_clases_abstractas;

import java.util.ArrayList;
import java.util.Iterator;

public class Equipo {

    private String nombre;
    private ArrayList<Jugador> jugadores;

    public Equipo(String nombre) {
        this.nombre = nombre;
        jugadores = new ArrayList<>();
    }

    private boolean valido(double n) {
        return n >= 0 && n <= 1;
    }

    public String agregaDelantero(String nombre, double velocidad, double potencia) {

        if (!valido(velocidad))
            return "Imposible crear un delantero con velocidad = " + velocidad;

        if (!valido(potencia))
            return "Imposible crear un delantero con potencia = " + potencia;

        jugadores.add(new Delantero(nombre, velocidad, potencia));
        return "Jugador agregado";
    }

    public String agregaDefensor(String nombre, double velocidad, double potencia) {

        if (!valido(velocidad))
            return "Imposible crear un defensor con velocidad = " + velocidad;

        if (!valido(potencia))
            return "Imposible crear un defensor con potencia = " + potencia;

        jugadores.add(new Defensor(nombre, velocidad, potencia));
        return "Jugador agregado";
    }

    public String agregaArquero(String nombre, double velocidad, double potencia) {

        if (!valido(velocidad))
            return "Imposible crear un arquero con velocidad = " + velocidad;

        if (!valido(potencia))
            return "Imposible crear un arquero con potencia = " + potencia;

        jugadores.add(new Arquero(nombre, velocidad, potencia));
        return "Jugador agregado";
    }

    public void eliminaJugador(Jugador jugador) {
        jugadores.remove(jugador);
    }

    public Iterator<Jugador> getJugadores() {
        return jugadores.iterator();
    }

    public double indiceDefensa() {
        double suma = 0;

        for (Jugador j : jugadores)
            suma += j.indiceDefensa();

        return suma;
    }

    public double indiceAtaque() {
        double suma = 0;

        for (Jugador j : jugadores)
            suma += j.indiceAtaque();

        return suma;
    }
}