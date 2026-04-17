/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.herberth_cuyuch.system;
import java.util.HashSet;
import org.herberth_cuyuch.model.*;

/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo!, este es mi primer objeto(Aun no esta)");
        //Asociar perro a principal 
        Perro tommy = new Perro();
        Perro perro2 = new Perro();
        
        System.out.println("Nombre "  + tommy.getNombre() + ".");
        
        tommy.setNombre("Tommy");
        
        System.out.println("Nombre despues del set: " + tommy.getNombre());
        
        System.out.println("Color " + tommy.getColor() + ".");
        
        tommy.setColor("verde ");
        
        System.out.println("Color despues del set; " + tommy.getColor());
        
        //tommy.nombre = "Angel";         

        tommy.ladrar();
        
        perro2.setNombre("Chuleta");
        perro2.setColor("Negro");
        
        
        
        
        System.out.println("Esta vivo.");
        
        Gato artemis = new Gato();
        
        System.out.println("Nombre "  + artemis.getNombre() + ".");
        
        artemis.setNombre("Artemis");
        
        System.out.println("Nombre despues del set: " + artemis.getNombre());
        
        System.out.println("Color " + artemis.getColor() + ".");
        
        artemis.setColor("Amarillo");
        
        System.out.println("Color despues del set; " + artemis.getColor());
        
        artemis.maullar();
        
        System.out.println("Gato XD");
        
        
    }
    
}
