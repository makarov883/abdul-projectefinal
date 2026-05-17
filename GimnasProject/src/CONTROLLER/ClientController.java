package CONTROLLER;

import MODEL.Client;
import UTILS.Logger;
import database.Connexio;

import java.sql.*;
import java.util.ArrayList;

/**
 * Controlador encarregat de gestionar
 * les operacions relacionades amb clients.
 * 
 * @author M4KAROV
 */
public class ClientController {
    
    /**
    * Afegeix un nou client al sistema.
    */
    public void afegirClient(String nom, String email) {

        try {

            Connection conn = Connexio.connectar();

            String sql =
            "INSERT INTO usuaris (nom, email, password, rol) VALUES (?, ?, '1234', 'client')";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nom);
            ps.setString(2, email);

            ps.executeUpdate();

            Logger.log("Client creat: " + nom);

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    /**
    * Obté tots els clients de la base de dades.
    * 
    * @return llista de clients
    */
    public ArrayList<Client> obtenirClients() {

        ArrayList<Client> llista = new ArrayList<>();

        try {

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
    
    /**
    * Elimina un client segons el seu identificador.
    * 
    * @param id identificador del client
    */
    public void eliminarClient(int id){

        try {

            Connection conn = Connexio.connectar();

            String sql = "DELETE FROM usuaris WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            Logger.log("Client eliminat ID: " + id);

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    
    /**
    * Modifica les dades d'un client existent.
    * 
    * @param id identificador del client
    * @param nom nou nom del client
    * @param email nou correu electrònic
    */
    public void modificarClient(int id, String nom, String email){

        try {

            Connection conn = Connexio.connectar();

            String sql =
            "UPDATE usuaris SET nom=?, email=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nom);
            ps.setString(2, email);
            ps.setInt(3, id);

            ps.executeUpdate();

            Logger.log("Client modificat ID: " + id);

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}