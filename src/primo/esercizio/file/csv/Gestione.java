/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primo.esercizio.file.csv;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author lin.elena
 */
public class Gestione {
   ArrayList<Presenza> lista;
   
   public Gestione(){
       lista = new ArrayList<>();
   }
    
    public void addPresenza(String line){
        String[] dati = line.split(",");
         
    }
}
