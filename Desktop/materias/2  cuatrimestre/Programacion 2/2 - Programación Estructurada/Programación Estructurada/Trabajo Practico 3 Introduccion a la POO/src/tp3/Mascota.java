/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Mascota {
    public String nombre;
    public String especie;
    public int edad;
    
    public void mostrarInfo () {
        System.out.println(nombre + " " + especie  + " " + edad + " " + "años");
    }
        public void cumplirAnios (int anios) {
            edad += anios;
        
    }
}
