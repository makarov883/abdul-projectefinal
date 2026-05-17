package CONTROLLER;

import MODEL.Activitat;
import MODEL.Client;
import UTILS.Logger;
import database.Connexio;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import java.util.ArrayList;


/**
 * Controlador encarregat de gestionar
 * les operacions relacionades amb activitats.
 * 
 * @author M4KAROV
 */
public class ActivitatsController {
     
    
    /**
    * Afegeix una nova activitat.
    *  
    * @param nom nom de l'activitat
    * @param places nombre de places disponibles
    */
    public void afegirActivitat(String nom, int places){

        try{

            Connection conn = Connexio.connectar();

            String sql = "INSERT INTO activitats (nom, places) VALUES (?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nom);
            ps.setInt(2, places);

            ps.executeUpdate();

            System.out.println("Activitat afegida");
            
            Logger.log("Activitat afegida: " + nom);

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
     
    
    /**
    * Obté totes les activitats de la base de dades.
    * 
    * @return llista d'activitats
    */
    public ArrayList<Activitat> obtenirActivitats() {

        ArrayList<Activitat> llista = new ArrayList<>();

        try {

            Connection conn = Connexio.connectar();

            String sql = "SELECT * FROM activitats";

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){

                Activitat a = new Activitat(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getInt("places")
                );

                llista.add(a);
            }

        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        return llista;
    }
    
    /**
    * Elimina una activitat segons el seu identificador.
    * 
    * @param id identificador de l'activitat
    */
    public void eliminarActivitat(int id){

        try {

            Connection conn = Connexio.connectar();

            String sql = "DELETE FROM activitats WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();
            
            Logger.log("Activitat eliminada ID: " + id);

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    /**
    * Modifica les dades d'una activitat.
    * 
    * @param id identificador de l'activitat
    * @param nom nou nom de l'activitat
    * @param places nou nombre de places
    */
    public void modificarActivitat(int id, String nom, int places){

    try{

        Connection conn = Connexio.connectar();

        String sql = "UPDATE activitats SET nom=?, places=? WHERE id=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, nom);
        ps.setInt(2, places);
        ps.setInt(3, id);
        
        Logger.log("Activitat modificada ID: " + id);

        ps.executeUpdate();

    } catch(Exception e){
        System.out.println(e.getMessage());
    }
}
    
    /**
    * Obté tots els clients registrats al sistema.
    * 
    * @return llista de clients
    */
    public ArrayList<Client> obtenirClients(){

    ArrayList<Client> llista = new ArrayList<>();

    try{

        Connection conn = Connexio.connectar();

        String sql = "SELECT * FROM usuaris WHERE rol='client'";

        Statement st = conn.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){

            Client c = new Client(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("email")
            );

            llista.add(c);
        }

    } catch(Exception e){
        System.out.println(e.getMessage());
    }

    return llista;
   }
}