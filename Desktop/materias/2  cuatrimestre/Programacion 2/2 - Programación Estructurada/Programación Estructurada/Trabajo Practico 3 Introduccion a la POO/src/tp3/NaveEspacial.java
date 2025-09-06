/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Niko_
 */
public class NaveEspacial {
    public String nombre;
    public int combustible;
    
    public void despegar () {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println("La nave " + nombre + " ah despegado!");
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para despegar.");
        }
      }
    
    public void avanzar (int distancia) {
        int consumo = distancia * 2;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzo " + distancia + " km.");
        } else {
            System.out.println(nombre + " no tiene suficiente combustble para avanzar.");
        }
    }
    
    public void recargarCombustible (int cantidad) {
        int limite = 100;
        if (combustible + cantidad <= limite) {
            combustible += cantidad;
            System.out.println(nombre + " recargo " + cantidad + " de combustible.");
        } else {
            combustible = limite;
            System.out.println(nombre + " se recargo al maximo (" + limite + ")");
        }
    }
    
    void mostrarEstado () {
        System.out.println(nombre + "\n Combustible: " + combustible + " /100");
    }
}
    

