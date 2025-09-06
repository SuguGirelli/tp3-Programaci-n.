/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Estudiante {
    public String nombre;
    public String apellido;
    public String curso;
    public int calificacion;
    
    void mostrarInfo () {
        System.out.println("Datos del Alumno: " + nombre + " " + apellido + " " + curso + " " + calificacion + " ");
    }
    // A continuacion en ambos metodos usaremos el tipo int y no void ya que lo que buscamos es que la calificacion suba o baje y tenerla a mano para cualquier tipo de uso mas adelante en el programa sin la necesidad de usar un getter para obtenerla. Si no, podriamos optar por metodos de tipo void y que nos devuelvan el print de la calificacion subiendo o bajando. Para este caso yo personalmente queria usar el metodo mostrarInfo en mi codigo.
    
   public int subirCalificacion (int puntos) {
      return calificacion += puntos;
   }
    
    public int bajarCalificacion (int puntos) {
      return  calificacion -= puntos;
    }
}
