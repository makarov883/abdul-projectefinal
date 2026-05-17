package MODEL;

/**
 * Classe que representa una activitat del gimnàs.
 * 
 * @author M4KAROV
 */
public class Activitat {

    private int id;
    private String nom;
    private int places;
    
    /**
    * Constructor de la classe Activitat.
    */
    public Activitat(int id, String nom, int places) {
        this.id = id;
        this.nom = nom;
        this.places = places;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getPlaces() {
        return places;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPlaces(int places) {
        this.places = places;
    }
}

   