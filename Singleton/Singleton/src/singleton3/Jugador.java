/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton3;

/**
 *
 * @author ASUS
 */
public class Jugador {
      private int vidas;

    public Jugador(int vidasIniciales) {
        this.vidas = vidasIniciales;
    }

    public void perderVida() {
        vidas--;
        System.out.println("Vidas restantes: " + vidas);
    }

    public int getVidas() {
        return vidas;
    }
}
