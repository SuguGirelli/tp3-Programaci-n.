/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        Gallina gallina1 = new Gallina ();
        Gallina gallina2 = new Gallina ();
        
        gallina1.idGallina = 2373;
        gallina1.edad = 2;
        gallina1.huevosPuestos = 7;
        
        gallina2.idGallina = 5202;
        gallina2.edad = 2;
        gallina2.huevosPuestos = 5;
        
        gallina1.mostraEstado();
        gallina2.mostraEstado();
        
        //Envejecen:
        gallina1.envejecer();
        gallina2.envejecer();
        
        //Ponen huevos:
        gallina1.ponerHuevo();
        gallina2.ponerHuevo();
        gallina2.ponerHuevo();
        
        gallina1.mostraEstado();
        gallina2.mostraEstado();
        
    }
}
