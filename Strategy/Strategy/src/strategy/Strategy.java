/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package strategy;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Strategy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
double monto=0;
int op;
Compra compra= new Compra();
        System.out.println("Ingrese el monto a pagar");
        monto= sc.nextDouble();
        sc.nextLine();
do{
    System.out.println("Opciones de Pago");
    System.out.println("1.Tarjeta de credito");
    System.out.println("2.Paypal");
    System.out.println("3.Efectivo");
    System.out.println("4.Salir");
    op= sc.nextInt();
    sc.nextLine();
    switch (op){
        case 1:
        
        compra.setmetodoPago(new PagoTarjeta());
        compra.realizarPago(monto);break;
        case 2:
           compra.setmetodoPago(new PagoPaypal());
        compra.realizarPago(monto); break;
        case 3:
            compra.setmetodoPago(new PagoEfectivo());
            
        compra.realizarPago(monto);break;
        case 4 : break;
        default:
            System.out.println("Opcion no valida!!");break;
    }
            
        }while(op!=4);
    }
    
}
