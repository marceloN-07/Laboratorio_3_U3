/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Strategy3;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Strategy3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Bono bono = new Bono();

        double monto=0;
int op;

        System.out.println("Ingrese el salario");
        monto= sc.nextDouble();
        sc.nextLine();
do{
    System.out.println("Opciones de Bonos");
    System.out.println("1.Trabajador");
    System.out.println("2.Administrativo");
    System.out.println("3.Jefe");
    System.out.println("4.Salir");
    op= sc.nextInt();
    sc.nextLine();
    switch (op){
        case 1:
        
        bono.setBono(new AumentoTrabajador());
        System.out.println(monto+bono.realizarAumento(monto));break;
        case 2:
           bono.setBono(new AumentoAdministrativo());
        System.out.println(monto+bono.realizarAumento(monto)); break;
        case 3:
            bono.setBono(new AumentoJefe());
        System.out.println(monto+bono.realizarAumento(monto));break;
        case 4 : break;
        default:
            System.out.println("Opcion no valida!!");break;
    }
            
        }while(op!=4);
    }
    
    
}
