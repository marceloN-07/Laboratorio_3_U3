/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory2;

/**
 *
 * @author ASUS
 */
public class PagosFactory {
    public static Pagos crearPago(int tipo){
        
        switch(tipo){
            case 1:
               return new Efectivo();
            case 2:
               return new Transferencia();
            case 3 :
               return new Tarjeta();
            case 4 :
                return new TarjetaD();
            case 5: 
                return new Deuna();
            default :
                System.out.println("Opcion de pago no disponible");
      
        }
      return null;
    }
}
