/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author ASUS
 */
public class Casco extends PersonajeDecorador{

    public Casco(Personaje personaje) {
        super(personaje);
    }

    @Override
    public String getDescripcion() {
return personaje.getDescripcion()+"+Casco";
    }

    @Override
    public int getDefensa() {
return personaje.getDefensa()+5;    }

    @Override
    public int getAtaque() {
return personaje.getAtaque();
    }

    @Override
    public int getVelocidad() {
return personaje.getVelocidad();    }

    @Override
    public int getVida() {
return personaje.getVida()+2;
    }
    
}
