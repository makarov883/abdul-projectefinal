package CONTROLLER;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.*;

/**
 * Controlador encarregat de gestionar
 * operacions relacionades amb fitxers XML.
 * 
 * @author M4KAROV
 */
public class XMLController {
    
    /**
    * Obté el rol d'un usuari a partir del seu correu electrònic
    * llegint la informació des d'un fitxer XML.
    * 
    * @param email correu electrònic de l'usuari
    * @return rol de l'usuari
    */
    public String obtenirRol(String email){

        try{

          File file = new File(System.getProperty("user.dir") + "/src/XML/usuaris.xml");

            DocumentBuilderFactory dbf =
                DocumentBuilderFactory.newInstance();

            DocumentBuilder db =
                dbf.newDocumentBuilder();

            Document doc = db.parse(file);

            NodeList llista =
                doc.getElementsByTagName("usuari");

            for(int i=0; i<llista.getLength(); i++){

                Element e = (Element) llista.item(i);

                String xmlEmail =
                    e.getElementsByTagName("email")
                    .item(0)
                    .getTextContent();

                String rol =
                    e.getElementsByTagName("rol")
                    .item(0)
                    .getTextContent();

                System.out.println(xmlEmail);

                if(xmlEmail.trim().equals(email.trim())){

                    return rol;

                }
            }

        } catch(Exception e){

            System.out.println(e.getMessage());

        }

        return null;
    }
}