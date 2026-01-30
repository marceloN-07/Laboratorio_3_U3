/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adapted;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Adapted {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner (System.in);

Pago pago = new PagoAdapter(new PagoEuro(), new PagoPesos(), new PagoReal());

        System.out.println("Cuanto desea transferir");
        
        double dinero= sc.nextDouble();
        sc.nextLine();
        pago.pagar(dinero);
       
    
    }
    
}
