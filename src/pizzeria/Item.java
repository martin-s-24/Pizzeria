/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzeria;

/**
 *
 * @author martin
 */
public class Item {
    
    private int id; 
    private String nombre; 
    private int valor; 

    public Item(String nombre, int valor) {
        this.id = 0;
        this.nombre = nombre;
        this.valor = valor;
    }
    
        // GETTERS
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getValor() {
        return valor;
    }

    // SETTER para id (si la pizzería asigna ids más adelante)
    public void setId(int id) {
        this.id = id;
    }
}
