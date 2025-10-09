/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedido;

import java.util.ArrayList;
import pizzeria.Cliente;
import pizzeria.Item;

/**
 *
 * @author martin
 */
public abstract class Pedido {
    
    protected Cliente cliente;
    protected ArrayList <Item> items;

    public Pedido(Cliente cliente, ArrayList<Item> items) {
        this.cliente = cliente;
        this.items = items;
    }
    
    
    // GETTERS
    public ArrayList<Item> getItems() {
        return items;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
