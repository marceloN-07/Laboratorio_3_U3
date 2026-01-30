/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorjuego;

/**
 *
 * @author ASUS
 */
public class Espada extends PersonajeDecorador {

    public Espada(Personaje personaje) {
        super(personaje);
    }

    @Override
    public String getDescripcion() {
return personaje.getDescripcion()+" + Espada ";
    }

    @Override
    public int getDefensa() {
return personaje.getDefensa();
        }

    @Override
    public int getAtaque() {
return personaje.getAtaque()+10;
        }

    @Override
    public int getVelocidad() {
return personaje.getVelocidad()-1;    }

    @Override
    public int getVida() {
return personaje .getVida();    }
    
}
