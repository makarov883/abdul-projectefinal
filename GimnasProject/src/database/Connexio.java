package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/**
 * Classe encarregada de gestionar
 * la connexió amb la base de dades MySQL.
 * 
 * @author M4KAROV
 */
public class Connexio {
    
    /**
    * Estableix la connexió amb la base de dades.
    * 
    * @return connexió activa
    */
    public static Connection connectar() {
        try {
             Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gimnas",
                "root",
                "abdul"
            );
         System.out.println("Connexió correcta!");
          return conn;
          
         } catch (Exception e) {
            System.out.println("Error connexió BD: " + e.getMessage());
            return null;
        }
    }
}