/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primo.esercizio.file.csv;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;

/**
 *
 * @author zxt02
 */
public class GestitoreFile {
    String filePath;
    ArrayList<Presenza> lista;
    
     public GestitoreFile(String filePath){
         this.filePath = filePath;
         lista = new ArrayList<>();
     }
     
     public ArrayList<Presenza> getLista(){
         return lista;
     }
     
     public void addPresenza(String line) throws ParseException{
        String[] dati = line.split(",");
        Presenza p = new Presenza(dati);
        lista.add(p);
    }
     
    public void leggeFile() throws FileNotFoundException, IOException, ParseException{
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            int i = 0;
            while((line = reader.readLine()) != null){
                if(i != 0){
                    addPresenza(line);
                }
                i++;
            }
        }
    }
    
    public void writeFile(Presenza p) throws IOException{
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            writer.append(p.line());
        }
    }
}
