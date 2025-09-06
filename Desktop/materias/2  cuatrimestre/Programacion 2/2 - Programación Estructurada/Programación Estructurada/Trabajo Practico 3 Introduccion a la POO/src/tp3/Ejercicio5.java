/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Ejercicio5 {
     public static void main(String[] args) {
         NaveEspacial a1 = new NaveEspacial ();
         a1.nombre = "Nave 1";
         a1.combustible = 50;
         
         //Primer intento de avance:
         a1.avanzar(30);
         
         //Recarga  y avance:
         a1.recargarCombustible(50);
         a1.despegar();
         a1.avanzar(40);
         
         //Estado:
         a1.mostrarEstado();
         
         
     }
    
}
