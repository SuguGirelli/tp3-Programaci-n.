/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Ejercicio3 {
     public static void main(String[] args) {
         Libro lb = new Libro();
         
          //Al tener tanto el titulo como el autor en private no podesmos settear sus nombres sin un setter.
          
          //Año invalido:
         lb.setAñoPublicacion(-100);
         
         //Año real:
         lb.setAñoPublicacion(2004);
         
         //Mostramos información final:
         lb.mostrarInfo();
         
         
     }
    
}
