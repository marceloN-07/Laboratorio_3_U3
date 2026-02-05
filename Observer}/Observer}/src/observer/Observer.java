/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package observer;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Observer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner (System.in);
int op;
String titulo="";
Canal canal = new Canal();
do{
    System.out.println("-0-0-0-Youtube-0-0-0-");
    System.out.println("1.Suscribete");
    System.out.println("2.Subir video");
    System.out.println("3.Ver notificacioens");   
    System.out.println("4.Salir");
    System.out.println("Ingrese una opcion");
    op= sc.nextInt();
    sc.nextLine();
    switch (op)
    {
        case 1:
            System.out.println("Ingrese su nombre");
            String nombre= sc.nextLine();
            canal.suscribirse(new Usuario(nombre));break;
        case 2:
            System.out.println("Ingrese el nombre del video");
            titulo = sc.nextLine();
            canal.subir(titulo);break;
        case 3:
            canal.notificar(titulo);break;
        case 4:
            break;
        default:
            System.out.println("Opcion no valida");break;
    }
}while(op!=4);
sc.close();
    }
    
}
