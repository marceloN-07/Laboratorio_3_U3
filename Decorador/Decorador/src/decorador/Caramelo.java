/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorador;

/**
 *
 * @author ASUS
 */
public class Caramelo extends BebidaDecorador {

    public Caramelo(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescripcion() {
return bebida.getDescripcion()+"+Caramelo";
    }

    @Override
    public double getCosto() {
return bebida.getCosto()+0.75;
        }
    
}
