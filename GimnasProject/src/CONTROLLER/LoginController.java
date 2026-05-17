    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
package CONTROLLER;

/**
 * Controlador encarregat de gestionar
 * l'autenticació dels usuaris.
 * 
 * @author M4KAROV
 */
import database.Connexio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {
     
    /**
    * Verifica les credencials d'un usuari.
    * 
    * @param email nom d'usuari
    * @param password contrasenya de l'usuari
    * @return true si l'usuari és correcte
    */
    public boolean validarUsuaris(String email, String password) {

        try {
            Connection conn = Connexio.connectar();

            String sql = "SELECT * FROM usuaris WHERE email=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // si troba usuari = OK

        } catch (Exception e) {
            System.out.println("Error login: " + e.getMessage());
            return false;
        }
    }
    
    /**
    * Verifica les credencials d'un usuari i retorna
    * el seu rol dins del sistema.
    * 
    * @param email correu electrònic de l'usuari
    * @param password contrasenya de l'usuari
    * @return rol de l'usuari si existeix
    */
    public String obtenirRol(String email, String password) {

    try {
        Connection conn = Connexio.connectar();

        String sql = "SELECT rol FROM usuaris WHERE email=? AND password=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getString("rol");
        }

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }

    return null;
}
  
}
    