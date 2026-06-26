package tp13_clases_abstractas;

import java.util.Iterator;

public class Main2 {

    public static void main(String[] args) {

        Equipo equipo = new Equipo("River");

        System.out.println(equipo.agregaDelantero("Julián", 0.9, 0.8));
        System.out.println(equipo.agregaDefensor("Pezzella", 0.7, 0.6));
        System.out.println(equipo.agregaArquero("Armani", 0.8, 0.7));

        System.out.println("Índice de ataque: " + equipo.indiceAtaque());
        System.out.println("Índice de defensa: " + equipo.indiceDefensa());

        Iterator<Jugador> it = equipo.getJugadores();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}