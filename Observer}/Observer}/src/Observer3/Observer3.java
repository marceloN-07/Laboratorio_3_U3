/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Observer3;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Observer3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int op;
Juego usuario = null;
do{
     System.out.println("-0-0-0-T'Juegos-0-0-0-");
    System.out.println("1.Agregar Juego");
    System.out.println("2.Agregar Usuario");
    System.out.println("3.Ver usuarios notificados");   
    System.out.println("4.Salir");
    System.out.println("Ingrese una opcion");
    op= sc.nextInt();
    sc.nextLine();
    switch (op)
    {
        case 1:
            System.out.println("Ingrese el nombre del juego");
            String njuego= sc.nextLine();
            usuario=new Juego(njuego); break;
        case 2:
            System.out.println("Ingrese el nombre del usuario");
            String nusuario = sc.nextLine();
            usuario.agregarUsuario(new Tienda(nusuario));
            break;
        case 3:
            usuario.mostrarClientesNotificados();
            break;
        case 4:
            break;
        default:
            System.out.println("Opcion no valida");break;
}
    }while(op!=4);
sc.close();
    
    }
    
}
