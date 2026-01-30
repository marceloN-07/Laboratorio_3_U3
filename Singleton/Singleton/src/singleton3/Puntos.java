/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton3;

/**
 *
 * @author ASUS
 */
public class Puntos {

    private int puntos;

    public Puntos() {
        puntos = 0;
    }

    public void sumarP(int cantidad) {
        puntos += cantidad;
        System.out.println("Puntos: " + puntos);
    }

    public int getPuntos() {
        return puntos;
    }
}

