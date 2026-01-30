/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author ASUS
 */
public class Baculo extends PersonajeDecorador{

    public Baculo(Personaje personaje) {
        super(personaje);
    }

    @Override
    public String getDescripcion() {
return personaje.getDescripcion()+" Baculo";
    }

    @Override
    public int getDefensa() {
return personaje.getDefensa()+1;    }

    @Override
    public int getAtaque() {
return personaje.getAtaque()+10;    }

    @Override
    public int getVelocidad() {
return personaje.getVelocidad();    }

    @Override
    public int getVida() {
return personaje.getVida()+5;    }
    
}
