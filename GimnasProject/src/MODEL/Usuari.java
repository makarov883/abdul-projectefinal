package MODEL;

/**
 * Classe que representa un usuari del sistema.
 * 
 * @author M4KAROV
 */
public class Usuari {

    protected int id;
    protected String nom;
    protected String email;
    
    /**
    * Constructor de la classe Usuari.
    */
    public Usuari(int id, String nom, String email) {

        this.id = id;
        this.nom = nom;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }
}