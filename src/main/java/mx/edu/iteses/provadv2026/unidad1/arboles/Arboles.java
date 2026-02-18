/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.iteses.provadv2026.unidad1.arboles;

import java.util.ArrayList;
import java.util.List;
import mx.edu.iteses.provadv2026.unidad1.arboles.Nodo.Nodo;

/**
 *
 * @author M. Tovar
 */
public class Arboles {

     public static void main(String[] args) {
        Nodo raiz = new Nodo("Abuelo Antonio");
        
        //primera generacion de hijos
        Nodo hijo1 = new Nodo("Guero");
        Nodo hijo2 = new Nodo("Jaime");
        raiz.agregarHIjo(hijo1);
        raiz.agregarHIjo(hijo2);
        
        
        
        //segunda generacion, nietos (hijos de Francisco) 
        Nodo nieto1 = new Nodo("Santi");
        Nodo nieto2 = new Nodo("Toño");
        hijo1.agregarHIjo(nieto1);
        hijo2.agregarHIjo(nieto2);
        
        
        //Tercera generacion(hija de Jaime)
        Nodo nieta3 = new Nodo("Jaimito");
        hijo2.agregarHIjo(nieta3);
        
        
        
        //Tercera generacion, bisnietos(Hijos de Toño)
        Nodo bisnieto1 = new Nodo("Shalma");
        nieto1.agregarHIjo(bisnieto1);
        
        
        //la estructura del arbol
         System.out.println("Arbol Genealogico");
         raiz.imprimirHijos("");
         
         
         
         //raiz y hojas
         System.out.println("\nRespuestas");
         System.out.println("¿Quien es la raiz? " + raiz.getNombre());
         
         //recolectar todas las hojas
         List<String>hojas= new ArrayList<>();
         encontrarHojas(raiz, hojas);
         
         // Mostrar hojas
         System.out.print("¿Quienes son las hojas? ");
         for (int i = 0; i < hojas.size(); i++) {
             System.out.print(hojas.get(i));
             if (i < hojas.size() - 1) {
                 System.out.print(" ");
             }
         }
         System.out.println();
     }

    // Metodo recursivo para encontrar todos los nodos hoja
    public static void encontrarHojas(Nodo nodo, List<String> listaHojas) {
        if (nodo.esHoja()) {
            listaHojas.add(nodo.getNombre());
        } else {
            for (Nodo hijo : nodo.getHijos()) {
                encontrarHojas(hijo, listaHojas);
            }
        }
    }
}