/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.iteses.provadv2026.unidad1.arboles.Nodo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author M. Tovar
 */
public class Nodo {
    private String nombre;
    private List<Nodo> hijos;

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>();
    }

    public void agregarHIjo(Nodo hijo) {
        this.hijos.add(hijo);
    }

    public boolean esHoja() {
        return this.hijos.isEmpty();
    }

   
    public String getNombre() {
        return nombre;
    }

    
    public List<Nodo> getHijos() {
        return hijos;
    }

    public void imprimirHijos(String separador) {
        System.out.println(separador + "---" + this.nombre);
        for (Nodo hijo : hijos) {
            hijo.imprimirHijos(separador + "---");
        }
    }
}