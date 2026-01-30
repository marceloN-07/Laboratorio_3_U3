/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package composite;

/**
 *
 * @author ASUS
 */
public class Composite {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Archivo a1 = new Archivo("Titi me pregunto.mp3 ",4000);
       Archivo a2 = new Archivo("Amor prohibido.mp3 ",5000);
       Archivo a3 = new Archivo("Mi foto.Jpg ",1000);
        Carpeta raiz = new Carpeta("Mi PlayList ");
        
        Carpeta imagenes = new Carpeta ("Imagenes");
        
        raiz.agregar(a1);
        raiz.agregar(imagenes);
        raiz.agregar(a2);
        imagenes.agregar(a3); 
        
        raiz.mostrar();
        System.out.println("Tamanio total : "+raiz.getTamanio()+"Kb");
    }
    
}
