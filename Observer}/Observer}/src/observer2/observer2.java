/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package observer2;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class observer2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int op ;
Producto producto= null;
do{
     System.out.println("-0-0-0-Lenin's Fashion-0-0-0-");
    System.out.println("1.Agregar Producto");
    System.out.println("2.Agregar Cliente");
    System.out.println("3.Ver clienets notificados");   
    System.out.println("4.Salir");
    System.out.println("Ingrese una opcion");
    op= sc.nextInt();
    sc.nextLine();
    switch (op)
    {
        case 1:
            System.out.println("Ingrese el nombre del producto");
            String nproducto= sc.nextLine();
            producto =new Producto(nproducto); break;
        case 2:
            System.out.println("Ingrese el nombre del cliente");
            String ncliente = sc.nextLine();
            producto.agregarCliente( new Tienda(ncliente));break;
        case 3:
            producto.mostrarClientesNotificados();break;
        case 4:
            break;
        default:
            System.out.println("Opcion no valida");break;
}
    }while(op!=4);
sc.close();
    
}
}
