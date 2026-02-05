/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer3;

/**
 *
 * @author ASUS
 */
public class Tienda implements Usuario {
    private String nombre;

    public Tienda(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("Usuario: "+nombre+" obtuvo"+mensaje);    }

    @Override
    public String getNombre() {
return nombre;
    }
    
}
