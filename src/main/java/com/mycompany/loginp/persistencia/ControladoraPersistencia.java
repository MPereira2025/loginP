/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginp.persistencia;

import com.mycompany.loginp.Logica.User;
import java.util.List;

/**
 *
 * @author massi
 */
public class ControladoraPersistencia {
    UserJpaController userJpa = new UserJpaController();

    public List<User> traerUsuarios() {
        return userJpa.findUserEntities();
    }
}
