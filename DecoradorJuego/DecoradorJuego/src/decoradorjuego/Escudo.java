/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author ASUS
 */
public class Escudo extends PersonajeDecorador {

    public Escudo(Personaje personaje) {
        super(personaje);
    }

    @Override
    public String getDescripcion() {
return personaje.getDescripcion()+" + Escudo";
    }

    @Override
    public int getDefensa() {
return personaje.getDefensa()+10;
    }

    @Override
    public int getAtaque() {
return personaje.getAtaque();
    }

    @Override
    public int getVelocidad() {
return personaje.getVelocidad()-2;    }

    @Override
    public int getVida() {
return personaje.getVida()+5;
    }
    
}
