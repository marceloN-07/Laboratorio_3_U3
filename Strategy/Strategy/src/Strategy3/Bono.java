/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy3;

/**
 *
 * @author ASUS
 */
public class Bono {
    private Aumento aumento;
    public Bono(Aumento aumento){
        this.aumento= aumento;
    }
    public Bono(){
        
    }
    public void setBono(Aumento aumento){
        this.aumento= aumento;
    }
    public double realizarAumento(double monto){
        return  aumento.aumento(monto);
    }
}
