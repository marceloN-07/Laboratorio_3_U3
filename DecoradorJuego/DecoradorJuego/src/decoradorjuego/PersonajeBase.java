/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author ASUS
 */
public class PersonajeBase implements Personaje{

    @Override
    public String getDescripcion() {
return "Crash";
        }

    @Override
    public int getDefensa() {
return 10;
    }

    @Override
    public int getAtaque() {
return 10 ;
    }

    @Override
    public int getVelocidad() {
return 6;   
    }

    @Override
    public int getVida() {
return 8;
    }
    
}
