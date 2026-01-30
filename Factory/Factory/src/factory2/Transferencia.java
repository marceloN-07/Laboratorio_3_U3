/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory2;

/**
 *
 * @author ASUS
 */
public class Transferencia implements Pagos{

    @Override
    public void procesarPago(double monto) {
        System.out.println("Se pago en transferencia la cantidad de $"+monto);
        }
    
}
