/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Strategy2;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Strategy2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner (System.in);
Venta venta = new Venta();

        double monto=0;
int op;

        System.out.println("Ingrese el monto ");
        monto= sc.nextDouble();
        sc.nextLine();
do{
    System.out.println("Opciones de Descuento");
    System.out.println("1.Normal");
    System.out.println("2.VIP");
    System.out.println("3.Estudiante");
    System.out.println("4.Salir");
    op= sc.nextInt();
    sc.nextLine();
    switch (op){
        case 1:
        
        venta.setDescuento(new DescuentoNormal());
        System.out.println(monto-venta.calcularTotal(monto));break;
        case 2:
           venta.setDescuento(new DescuentoVIP());
        System.out.println(monto-venta.calcularTotal(monto)); break;
        case 3:
            venta.setDescuento(new DescuentoEstudiante());
        System.out.println(monto-venta.calcularTotal(monto));break;
        case 4 : break;
        default:
            System.out.println("Opcion no valida!!");break;
    }
            
        }while(op!=4);
    }
    
    }
    

