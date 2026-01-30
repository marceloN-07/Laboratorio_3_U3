/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package decoradorjuego;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class DecoradorJuego {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner (System.in);
int opcion;
  int op2;
 Personaje personaje = new PersonajeBase();
 Personaje guerra = new Guerrero();
 Personaje magia = new Mago();
 
do{
    System.out.println("----CRASH----");
    System.out.println("1.Prisionero");
    System.out.println("2.Guerrero");
    System.out.println("3.Mago");
    System.out.println("4..Ninguno");
    System.out.println("Elige tu Camino");
    opcion = sc.nextInt();
    sc.nextLine();
   
    switch(opcion){
        
        case 1:
            personaje= new PersonajeBase();
            System.out.println(personaje.getDescripcion());
            System.out.println("Ataque: "+personaje.getAtaque());
            System.out.println("Defensa: "+personaje.getDefensa());
            System.out.println("Velocidad:: "+personaje.getVelocidad());
            System.out.println("Vida: "+personaje.getVida());
           
            do{
            System.out.println("----EQUIPAMIENTO----");
            System.out.println("1.Espada");
            System.out.println("2.Escudo");
            System.out.println("3.Casco");
            System.out.println("4.Baculo");
                System.out.println("5.Nada");
            op2= sc.nextInt();
            sc.nextLine();
            switch(op2){
                case 1:
                    personaje= new Espada(personaje);
                    System.out.println(personaje.getDescripcion());
                    System.out.println("Espada Obtenida!!");
                     System.out.println("Ataque: "+personaje.getAtaque());
            System.out.println("Defensa: "+personaje.getDefensa());
            System.out.println("Velocidad:: "+personaje.getVelocidad());
            System.out.println("Vida: "+personaje.getVida());break;
                case 2:
                    personaje= new Escudo(personaje);
                    System.out.println(personaje.getDescripcion());
                    System.out.println("Escudo Obtenido!!");
                     System.out.println("Ataque: "+personaje.getAtaque());
            System.out.println("Defensa: "+personaje.getDefensa());
            System.out.println("Velocidad:: "+personaje.getVelocidad());
            System.out.println("Vida: "+personaje.getVida());break;
                case 3:
                  personaje= new Casco(personaje);
                    System.out.println(personaje.getDescripcion());
                    System.out.println("Casco Obtenido!!");
                     System.out.println("Ataque: "+personaje.getAtaque());
            System.out.println("Defensa: "+personaje.getDefensa());
            System.out.println("Velocidad:: "+personaje.getVelocidad());
            System.out.println("Vida: "+personaje.getVida()); break; 
                case 4:
                    System.out.println("EL PRISIONER NO PUEDE USAR ESTA ARMA!!");break;
                    
            }
            }while (opcion != 5);  
            break;
            
        case 2:
               guerra= new Guerrero();
            System.out.println(guerra.getDescripcion());
            
            System.out.println("Ataque: "+guerra.getAtaque());
            System.out.println("Defensa: "+guerra.getDefensa());
             System.out.println("Velocidad:: "+guerra.getVelocidad());
            System.out.println("Vida: "+guerra.getVida());
             
            do{
            System.out.println("----EQUIPAMIENTO----");
            System.out.println("1.Espada");
            System.out.println("2.Escudo");
            System.out.println("3.Casco");
            System.out.println("4.Baculo");
                System.out.println("5.Nada");
            op2= sc.nextInt();
            sc.nextLine();
            switch(op2){
                case 1:
                    guerra= new Espada(guerra);
                    System.out.println(guerra.getDescripcion());
                    System.out.println("Espada Obtenida!!");
                     System.out.println("Ataque: "+guerra.getAtaque());
            System.out.println("Defensa: "+guerra.getDefensa());
            System.out.println("Velocidad:: "+guerra.getVelocidad());
            System.out.println("Vida: "+guerra.getVida());break;
                case 2:
                    guerra= new Escudo(guerra);
                    System.out.println(guerra.getDescripcion());
                    System.out.println("Escudo Obtenido!!");
                     System.out.println("Ataque: "+guerra.getAtaque());
            System.out.println("Defensa: "+guerra.getDefensa());
            System.out.println("Velocidad:: "+guerra.getVelocidad());
            System.out.println("Vida: "+guerra.getVida());break;
                case 3:
                  guerra= new Casco(guerra);
                    System.out.println(personaje.getDescripcion());
                    System.out.println("Casco Obtenido!!");
                     System.out.println("Ataque: "+guerra.getAtaque());
            System.out.println("Defensa: "+guerra.getDefensa());
            System.out.println("Velocidad:: "+guerra.getVelocidad());
            System.out.println("Vida: "+guerra.getVida()); break; 
                case 4:
                    System.out.println("EL GUERRERO NO PUEDE USAR ESAT ARMA!!");break;
                    
            }
            }while (opcion != 5);  
            break;
            
        case 3:
              
            magia= new Mago();
            System.out.println(magia.getDescripcion());
            
            System.out.println("Ataque: "+magia.getAtaque());
            System.out.println("Defensa: "+magia.getDefensa());
             System.out.println("Velocidad:: "+magia.getVelocidad());
            System.out.println("Vida: "+magia.getVida());
             do{
            System.out.println("----EQUIPAMIENTO----");
            System.out.println("1.Espada");
            System.out.println("2.Escudo");
            System.out.println("3.Casco");
            System.out.println("4.Baculo");
                System.out.println("5.Nada");
            op2= sc.nextInt();
            sc.nextLine();
            switch(op2){
                case 1:
                    System.out.println("EL MAGO NO PUEDE USAR ESAT ARMA!!");
                case 2:
                    magia= new Escudo(magia);
                    System.out.println(magia.getDescripcion());
                    System.out.println("Escudo Obtenido!!");
                     System.out.println("Ataque: "+magia.getAtaque());
            System.out.println("Defensa: "+magia.getDefensa());
            System.out.println("Velocidad:: "+magia.getVelocidad());
            System.out.println("Vida: "+magia.getVida());break;
                case 3:
                  magia= new Casco(magia);
                    System.out.println(personaje.getDescripcion());
                    System.out.println("Casco Obtenido!!");
                     System.out.println("Ataque: "+magia.getAtaque());
            System.out.println("Defensa: "+magia.getDefensa());
            System.out.println("Velocidad:: "+magia.getVelocidad());
            System.out.println("Vida: "+magia.getVida()); break; 
                case 4:
magia= new Baculo(magia);
                    System.out.println(personaje.getDescripcion());
                    System.out.println("Casco Obtenido!!");
                     System.out.println("Ataque: "+magia.getAtaque());
            System.out.println("Defensa: "+magia.getDefensa());
            System.out.println("Velocidad:: "+magia.getVelocidad());
            System.out.println("Vida: "+magia.getVida()); break;                    
            }
            }while (opcion != 5);  
            break;
       
            case 4 : break;
            default :
                System.out.println("Esa opcion no existe");
                
    }
}while(opcion!=5);
sc.close();
    }
    
}
