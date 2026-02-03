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
   GestitoreFile gf;
   ArrayList<Studente> listaStudenti;
   
   public Gestione(String f){
       lista = new ArrayList<>();
       listaStudenti = new ArrayList<>();
       gf = new GestitoreFile(f);
   }
    
   public boolean checkEsiste(Studente s1, boolean stato){
       for(Studente s2 : listaStudenti){
           if(s1.getNome().equals(s2.getNome())){
               if(stato){
                    s2.addPresenza();
                }
                else{
                    s2.addAssenze();
                }
               return true;
           }
       }
       return false;
   }
   
    public void studenti(){
        String nome;
        boolean stato, primo = true;
        LocalDate data;
        Studente s;
        Presenza p;
        for(int i = 0; i < lista.size(); i++){
            p = lista.get(i);
            nome = p.getNome();
            stato = p.getStato();
            data= p.getData();
            s = new Studente(nome, data);
            if(stato){
                    s.addPresenza();
                }
                else{
                    s.addAssenze();
                }
            if(!primo){
                if(!checkEsiste(s, stato)){
                    listaStudenti.add(s);
                }
                
            }
            else{
                listaStudenti.add(s);
                primo = false;
            }
        }
    }
    
    public void stampaListStu(){
        for(Studente s : listaStudenti){
            System.out.println(s.getNome() + ", assenze: " + s.getNumAssenze() + ", presenze: " + s.getNumPresenze());
        }
    }
    public void leggeFile() throws FileNotFoundException, IOException, ParseException{
        gf.leggeFile();
        lista = gf.getLista();
    }
    
    public void numAssenze(){
        for(Studente s : listaStudenti){
            System.out.println(s.getNome() + ", assenze: " + s.getNumAssenze());
        }
    }
    
    
    public void studentiSemprePresenti(){
        for(Studente s : listaStudenti){
            if(s.getNumAssenze() == 0){
                System.out.println(s.getNome());
            }
        }
    }
    
    public boolean dateInRange(LocalDate date, LocalDate start, LocalDate end){
        if (date == null || start == null || end == null) {
            throw new IllegalArgumentException("Le date non possono essere null");
        }
        return (!date.isBefore(start)) && (!date.isAfter(end));
    }
    
    public void checkPresenzaInRange(LocalDate start, LocalDate end){
        ArrayList<Presenza> nomi = new ArrayList<>();
        ArrayList<String> lines = new ArrayList<>();
        for(Presenza p : lista){
            if(dateInRange(p.getData(), start, end)){
               nomi.add(p);
            }
        }
        for(int i = 0; i < nomi.size(); i++){
            int presenze = 0;
            for(int j = 0; j < nomi.size(); j++){
                if(nomi.get(j).getNome().equals(nomi.get(i).getNome())){
                    if(nomi.get(j).getStato()) presenze++;
                }
            }
            String line = nomi.get(i).getNome() + ", presenze: " + presenze;
            if(!lines.contains(line)) lines.add(line);
        }
        
        for(String line : lines){
            System.out.println(line);
        }
    }
    
}
