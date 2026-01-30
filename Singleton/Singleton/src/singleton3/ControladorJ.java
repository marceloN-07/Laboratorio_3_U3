/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton3;

/**
 *
 * @author ASUS
 */
public class ControladorJ {
     private static ControladorJ instancia;

    private Jugador jugador;
    private Puntos puntos;
    private Nivel nivel;

    // Constructor privado
    private ControladorJ() {
        jugador = new Jugador(3);
        puntos= new Puntos();
        nivel = new Nivel();
    }

    public static ControladorJ getInstancia() {
        if (instancia == null) {
            instancia = new ControladorJ();
        }
        return instancia;
    }

    // Métodos de alto nivel
    public void sumarPuntos(int puntosT) {
        puntos.sumarP(puntosT);
    }

    public void perderVida() {
        jugador.perderVida();
        if (jugador.getVidas() <= 0) {
            gameOver();
        }
    }

    public void subirNivel() {
        nivel.subirNivel();
    }

    private void gameOver() {
        System.out.println("GAME OVER");
    }
}
