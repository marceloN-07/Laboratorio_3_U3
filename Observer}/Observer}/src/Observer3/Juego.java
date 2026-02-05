/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer3;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class Juego {
 private String nombre;
 private List<Usuario> usuarios= new ArrayList<>();

    public Juego(String nombre) {
        this.nombre = nombre;
    }
 public void agregarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }
    public void  notificar(String mensaje){
        for(Usuario usuario: usuarios){
            usuario.actualizar(mensaje);
        }
    }
    public void mostrarClientesNotificados(){
            System.out.println("Usuarios Notificados "+nombre+" : ");
            for(Usuario usuario : usuarios){
                System.out.println("- "+usuario.getNombre());
            }
}
}
