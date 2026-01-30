/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton3;

/**
 *
 * @author ASUS
 */
public class Nivel {
        private int nivel;

    public Nivel() {
        nivel = 1;
    }

    public void subirNivel() {
        nivel++;
        System.out.println("Nivel actual: " + nivel);
    }

    public int getNivel() {
        return nivel;
    }
}
