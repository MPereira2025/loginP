/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginp.Logica;

import com.mycompany.loginp.persistencia.ControladoraPersistencia;
import java.util.List;

/**
 *
 * @author massi
 */
public class Controladora {
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public boolean verificarUsuario(String name, String password) {
        List<User> listaUsuarios = controlPersis.traerUsuarios();
        boolean result = false;
        for(User u : listaUsuarios){
            if(u.getUserName().equals(name) && u.getUserPass().equals(password)){
                result = true;
                return result;
            }
        }
        return result;
    }
}
