/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.herberth_cuyuch.model;

/**
 *
 * @author informatica
 */
public class Gato {
    
    //Atributos; Nombre y color.
    String nombre;
    String color;
    
    //Constructor
    public Gato(String nombre, String color){
        
        this.nombre = nombre;
        this.color = color;
                
        
    }
    
    public Gato (){};
    //Metodos o acciones del objeto
    public void maullar(){
    
        System.out.println("Miau, Miau");
    }    
        
    
    public String getNombre(){
            
        
        return this.nombre;
    
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getColor(){
        return this.color;
        
    }
    
    public void setColor(String color){
        this.color = color;
    }
    
}

    
    
    

