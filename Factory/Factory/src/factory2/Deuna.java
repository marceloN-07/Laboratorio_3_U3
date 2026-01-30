/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory2;

/**
 *
 * @author ASUS
 */
public class Deuna implements Pagos{

    @Override
    public void procesarPago(double monto) {
        System.out.println("Se pago por Deuna el monto de $"+monto);
    }
    
}
