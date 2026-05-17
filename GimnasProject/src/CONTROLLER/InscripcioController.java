package CONTROLLER;

import database.Connexio;
import java.sql.Connection;
import java.sql.PreparedStatement;


/**
 * Controlador encarregat de gestionar
 * les inscripcions dels clients.
 * 
 * @author M4KAROV
 */
public class InscripcioController {
    
    /**
    * Inscriu un client a una activitat.
    * 
    * @param idClient identificador del client
    * @param idActivitat identificador de l'activitat
    */
    public void inscriure(int idClient, int idActivitat) {

        try {

            Connection conn = Connexio.connectar();

            String sql = "INSERT INTO inscripcions (id_client, id_activitat) VALUES (?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idClient);
            ps.setInt(2, idActivitat);

            ps.executeUpdate();

            System.out.println("Inscripció feta!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}