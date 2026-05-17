package UTILS;

import java.io.FileWriter;
import java.io.PrintWriter;

/**
 * Classe encarregada de registrar esdeveniments
 * i accions del sistema en fitxers TXT.
 * 
 * @author M4KAROV
 */
public class Logger {
    
    /**
    * Guarda un missatge de registre al fitxer de logs.
    * 
    * @param missatge text del registre
    */
    public static void log(String missatge){

        try{

            FileWriter fw = new FileWriter(
           "C:\\Users\\M4KAROV\\Documents\\PROGRAMACIO PROJECTES\\GimnasProject\\logs.txt",
           true
           );

            PrintWriter pw = new PrintWriter(fw);

            pw.println(missatge);

            pw.close();

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}