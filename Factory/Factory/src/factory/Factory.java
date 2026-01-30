/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factory;
import java.util.Scanner;
        
/**
 *
 * @author ASUS
 */
public class Factory {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int op=0 ;
do{
    System.out.println("----FABRICA DE JUGUETES----");
    System.out.println("1.Crear Peluche");
    System.out.println("2.Crear Carro");
    System.out.println("3.Crear Barbie");
    System.out.println("4.Salir");
    System.out.println("Seleccione una opcion");
    op=sc.nextInt();
    sc.nextLine();
    Juguete juguete = JugueteFactory.crearJuguete(op);
    if(juguete != null){
        juguete.crear();
    }else{
        System.out.println("No se ha podido crear el juguete");
        
    }
}while(op!=4);
    sc.close();
    }
    
}
