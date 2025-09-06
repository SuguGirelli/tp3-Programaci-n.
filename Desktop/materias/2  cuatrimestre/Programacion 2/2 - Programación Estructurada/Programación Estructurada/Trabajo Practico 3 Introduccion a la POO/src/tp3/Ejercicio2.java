/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Ejercicio2 {
     public static void main(String[] args) {
    Mascota gato =  new Mascota ();
    
    gato.nombre = "Mantecado";
    gato.especie = "Gato siames";
    gato.edad = 7;
    
    gato.mostrarInfo();
    
    //Simulamos que pasan 3 años
         System.out.println("Luego de 3 años...");
    gato.cumplirAnios(3);
    
    gato.mostrarInfo();
    
    
    
    
     }
}
