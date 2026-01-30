/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory2;

/**
 *
 * @author ASUS
 */
public class Efectivo implements Pagos {
 double total;
    @Override
    public void procesarPago(double monto) {
   
    total= monto+total;
        System.out.println("Se pago en efectivo con el monto $"+ monto);
        System.out.println("El pago total en efectivo es $"+total);
    }
    
}
