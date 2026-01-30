/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite;

/**
 *
 * @author ASUS
 */
public class Archivo implements ComponenteArchivo {
    private String nombre;
    private int tamanio;

    public Archivo(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
    }

    
    
    @Override
    public void mostrar() {
        System.out.println("Archivo: "+nombre+" -Tamanio "+tamanio+"kb");    }

    @Override
    public int getTamanio() {
return tamanio;
     }
}
