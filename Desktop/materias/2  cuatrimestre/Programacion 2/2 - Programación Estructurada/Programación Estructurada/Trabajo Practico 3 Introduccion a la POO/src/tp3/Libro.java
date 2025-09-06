/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class Libro {
    private String titulo;
    private String autor;
    private int añoPublicacion;
    
    public void mostrarInfo () {
        System.out.println(titulo + " " + autor  + " " + añoPublicacion + " ");
    }
    
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int nuevoAño) {
        if (nuevoAño > 0 && nuevoAño <= 2025) {
            añoPublicacion = nuevoAño;
            System.out.println("Año de Publicación:  " + nuevoAño);
        } else {
            System.out.println("Año invalido: " + nuevoAño);
        }      
        }
    }
