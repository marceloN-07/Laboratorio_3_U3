/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapted;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class PagoAdapter implements Pago {
    private PagoEuro pagoEuro;
    private PagoPesos pagoPeso;
    private PagoReal pagoReal;
    private int op;
Scanner sc = new Scanner (System.in);
    
    public PagoAdapter(PagoEuro pagoEuro, PagoPesos pagoPeso, PagoReal pagoReal) {
        this.pagoEuro = pagoEuro;
        this.pagoPeso = pagoPeso;
        this.pagoReal = pagoReal;
    }

    @Override
    public void pagar(double monto) {
       do{
        System.out.println("Opcion de pago");
        System.out.println("1.Euro");
        System.out.println("2.Pesos");
        System.out.println("3.Real");
           System.out.println("4.Salir");
        op = sc.nextInt();
        sc.nextLine();
       
        switch(op)
        {
            case 1 : double euros= monto*0.84;    
    pagoEuro.pagarEuros(euros);break;
            case 2 :
               double pesos =  monto *3.667;
        pagoPeso.pagarPeso(pesos);break;
            case 3:
                      
        double real = monto *5.20;
        pagoReal.pagarReal(real);break;
            case 4 :break;
            default :
                System.out.println("Opcion no valida");break;
        }
        
            
        }while(op!=4);
  
    
    }


    
}
