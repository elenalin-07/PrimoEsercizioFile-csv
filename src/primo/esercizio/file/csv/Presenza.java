/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primo.esercizio.file.csv;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

/**
 *
 * @author lin.elena
 */
public class Presenza {
    private String nome, matricola, dati;
    private LocalDate data;
    private boolean stato;
    
    public Presenza(String[] dati) throws ParseException{
        data = LocalDate.parse(dati[0]);
        matricola = dati[1];
        nome = dati[2];
        stato = checkPresenza(dati[3]);
    }
    
    public boolean checkPresenza(String p){
        if(p.equals("PRESENTE")){
            return true;
        }
        return false;
    }
    
    public boolean getStato(){
        return stato;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String line(){
        String presenza = "ASSENTE";
        if(stato){
            presenza = "PRESENTE";
        }
        return data + "," + matricola + "," + nome + "," + presenza + "\n";
    }
    
    public LocalDate getData(){
        return data;
    }
}
