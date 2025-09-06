/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Gallina {
    public int idGallina;
    public int edad;
    public int huevosPuestos;
    
    public void ponerHuevo () {
    huevosPuestos ++;
            System.out.println("Gallina " + idGallina + " puso un huevo.");
}
    
    public void envejecer () {
        edad ++ ;
        System.out.println("Gallina n° " + idGallina + " ahora tiene " + edad + " años." );
    }
    
    public void mostraEstado () {
        System.out.println("Gallina: " + idGallina + "\nEdad: " + edad + "\nHuevos puestos: " + huevosPuestos);
    }
    
}
