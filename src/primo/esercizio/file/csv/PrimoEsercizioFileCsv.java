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
        Gestione g = new Gestione("0_PresenzeStudenti.csv");
        
        g.leggeFile();
        g.studenti();
        g.stampaListStu();
        
        System.out.println("\nil numero di assenze per ogni studente:");
        g.numAssenze();
        
        System.out.println("\ngli studenti sempre presenti:");
        g.studentiSemprePresenti();
        
        System.out.println("\nil numero di presenze degli studenti tra range:");
        g.checkPresenzaInRange(LocalDate.of(2026,01,15), LocalDate.of(2026,01,16));
    }
    
}
