/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factory2;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class FactoryPagos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int op=0 ;
double monto = 0.0;
do{
    
    System.out.println("----FABRICA DE JUGUETES----");
    System.out.println("1.Pagar por Efectivo");
    System.out.println("2.Pagar por Transferencia");
    System.out.println("3.Pagar por Tarjeta de Credito");
    System.out.println("4.Pagar por Tarjeta de Debito");
    System.out.println("5.Pagar por Deuna");
    System.out.println("6.Salir");
    System.out.println("Seleccione una opcion de pago");
    op=sc.nextInt();
    sc.nextLine();
    System.out.println("Ingrese el monto a pagar:");
    monto= sc.nextDouble();
    sc.nextLine();
    Pagos pagos = PagosFactory.crearPago(op);
    if(pagos != null){
        pagos.procesarPago(monto);
    }else{
        System.out.println("No se ha podido crear el juguete");
        
    }
}while(op!=5);
    sc.close();
    }
    
}
