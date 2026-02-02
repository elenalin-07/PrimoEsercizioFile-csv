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
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author lin.elena
 */
public class Gestione {
   ArrayList<Presenza> lista;
   String filePath;
   ArrayList<String> assenzeStudente;
   ArrayList<String> studentiPresenti;
   
   public Gestione(String f){
       lista = new ArrayList<>();
       assenzeStudente = new ArrayList<>();
       filePath = f;
       studentiPresenti = new ArrayList<>();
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
    
    public void numAssenze(){
        for(int i = 0; i < lista.size(); i++){
            int nAssenze = 0;
            String nome = lista.get(i).getNome();
            for(int j = 0; j < lista.size(); j++){
                if(lista.get(j).getNome().equals(nome)){
                    if(!lista.get(j).getStato()){
                        nAssenze++;
                    }
                }
            }
            assenzeStudente.add("nome: " + nome + " il numero di assenze: " + nAssenze);
        }
    }
    
    public boolean assenze(String n){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getNome().equals(n)){
                if(!lista.get(i).getStato()){
                    return false;
                }
            }
        }
        return true;
    }
    
    public void studentiPresenti(){
        for(int i = 0; i < lista.size(); i++){
            Presenza p = lista.get(i);
            if(assenze(p.getNome())){
                studentiPresenti.add(p.getNome());
            }
        }
    }
    
    public boolean dateInRange(LocalDate date, LocalDate start, LocalDate end){
        if (date == null || start == null || end == null) {
            throw new IllegalArgumentException("Le date non possono essere null");
        }
        return (!date.isBefore(start)) && (!date.isAfter(end));
    }
    
    public int checkPresenzaInRange(LocalDate start, LocalDate end){
        int numPresenze = 0;
        for(Presenza p : lista){
            if(dateInRange(p.getData(), start, end)){
                if(p.getStato()){
                    numPresenze++;
                }
            }
        }
        return numPresenze;
    }
    
    public ArrayList<String> getStudentiPresenti(){
        return studentiPresenti;
    }
    
    public ArrayList<String> getAssenzeStudenti(){
        return assenzeStudente;
    }
}
