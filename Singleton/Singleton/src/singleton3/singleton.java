/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package singleton3;

/**
 *
 * @author ASUS
 */
public class singleton {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ControladorJ juego = ControladorJ.getInstancia();
        juego.sumarPuntos(10);
        juego.perderVida();
        juego.subirNivel();
        juego.perderVida();
        juego.perderVida();
        }
}
