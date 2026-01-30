/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package singleton2;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class singleton {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc = new Scanner(System.in);
    ModuloVentas ventas = new ModuloVentas();
    ModuloFacturacion facturacion = new ModuloFacturacion();
    int op;
    double monto,montof;
    do{
        System.out.println("SISTEMA CAJA REGISTRADORA");
        System.out.println("1.Registrar venta");
        System.out.println("2.Registrar factura");
        System.out.println("3.Ver total ventas");
        System.out.println("4.Ver total Facturas");
        System.out.println("5.Total");
        System.out.println("6.Salir");
        op= sc.nextInt();
        sc.nextLine();
        switch(op){
            case 1: System.out.println("Inrese en monto de la venta");
            monto = sc.nextDouble();
            sc.nextLine();
            ventas.vender(monto);
            //facturacion.favturar(monto);
            break;
            case 2:
                System.out.println("Ingrese el monto en factura");
            montof = sc.nextDouble();
            sc.nextLine();
            facturacion.favturar(montof);
            
            case 3:
                CajaRegistradora caja = CajaRegistradora.getInstancia();
                System.out.println("Total acumulado en la caja:"+caja.getTotalVentas());
                break;
            case 4 :
                CajaRegistradora cajaf = CajaRegistradora.getInstancia();
                System.out.println("Total facturado: "+cajaf.getTotalFacturas());break;
            case 5:
                CajaRegistradora cajat= CajaRegistradora.getInstancia();
                System.out.println("Total de la caja: "+cajat.getTotal());
                break;
            case 6:
                op=0;
                break;
            default: System.out.println("Opcion no valida");
        }
    }while(op!=0);
    sc.close();
    }
    
}
