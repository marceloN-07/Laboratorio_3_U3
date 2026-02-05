/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy3;

/**
 *
 * @author ASUS
 */
public class AumentoTrabajador implements Aumento{

    @Override
    public double aumento(double monto) {
        return monto*0.05;
    }
    
}
