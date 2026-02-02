/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package primo.esercizio.file.csv;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;

/**
 *
 * @author lin.elena
 */
public class PrimoEsercizioFileCsv {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException, FileNotFoundException, ParseException{
        Gestione gestioneFile = new Gestione("0_PresenzeStudenti.csv");
        
        gestioneFile.leggeFile();
        gestioneFile.numAssenze();
        ArrayList<String> assenzeStudenti = gestioneFile.getAssenzeStudenti();
        gestioneFile.studentiPresenti();
        ArrayList<String> studentiPresenti = gestioneFile.getStudentiPresenti();
        
        LocalDate start = LocalDate.of(2026, 01, 15);
        LocalDate end = LocalDate.of(2026, 01, 16);
        
        int numPresenti = gestioneFile.checkPresenzaInRange(start, end);
        
        for(String line: assenzeStudenti){
            System.out.println(line);
        }
        
        for(String line: studentiPresenti){
            System.out.println("studenti sempre presenti:");
            System.out.println(line);
        }
        
        System.out.println("il numero dei studenti presenti tra range: " + numPresenti);
    }
    
}
