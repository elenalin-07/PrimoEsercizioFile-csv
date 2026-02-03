/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primo.esercizio.file.csv;

import java.time.LocalDate;

/**
 *
 * @author zxt02
 */
public class Studente {
    private String nome;
    private int numPresenze, numAssenze;
    private LocalDate data;
    
    public Studente(String nome, LocalDate data){
        this.nome = nome;
        this.data = data;
        numPresenze = 0;
        numAssenze = 0;
    }
    
    public void addPresenza(){
        numPresenze++;
    }
    
    public void addAssenze(){
        numAssenze++;
    }
    
    public LocalDate getData(){
        return data;
    }
    
    public int getNumPresenze(){
        return numPresenze;
    }
    
    public int getNumAssenze(){
        return numAssenze;
    }
    
    public String getNome(){
        return nome;
    }
}
