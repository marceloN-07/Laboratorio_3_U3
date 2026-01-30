/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author ASUS
 */
public class Guerrero implements Personaje{

    @Override
    public String getDescripcion() {
return "Gark";    }

    @Override
    public int getDefensa() {
return 11;    }

    @Override
    public int getAtaque() {
return 15;    }

    @Override
    public int getVelocidad() {
return 5;    }

    @Override
    public int getVida() {
return 10 ;   }
    
}
