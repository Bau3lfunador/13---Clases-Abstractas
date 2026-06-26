package tp13_clases_abstractas;

public class Defensor extends Jugador {

    public Defensor(String nombre, double velocidad, double potencia) {
        super(nombre, velocidad, potencia);
    }

   
    public double indiceDefensa() {
        return velocidad * velocidad;
    }

  
    public double indiceAtaque() {
        return potencia * potencia;
    }

    
    public String toString() {
        return "Defensor - " + nombre;
    }
}