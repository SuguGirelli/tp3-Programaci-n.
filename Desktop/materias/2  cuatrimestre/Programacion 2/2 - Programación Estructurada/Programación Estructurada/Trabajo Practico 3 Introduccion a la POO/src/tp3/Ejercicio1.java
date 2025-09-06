/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Ejercicio1{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Estudiante a = new Estudiante();
        a.mostrarInfo();
        
        a.nombre = "Nicolas";
        a.apellido = "Girelli";
        a.curso = "1ro A";
        a.calificacion = 6;
        
        a.mostrarInfo();
        
        a.subirCalificacion(3);
        a.mostrarInfo();
        
        a.bajarCalificacion(2);
        a.mostrarInfo();
        
        
        
        
    }
    
}
