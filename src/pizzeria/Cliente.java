/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzeria;

import java.util.ArrayList;
import pedido.Pedido;

/**
 *
 * @author martin
 */
public class Cliente {
    private String nombre; 
    private ArrayList <Pedido> pedidos;

    public Cliente(String nombre) {
        this.nombre = nombre;
        this.pedidos = new ArrayList<>();
    }
    
        // GETTERS
    public String getNombre() {
        return nombre;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }
    
    
    public boolean addPedido (Pedido pedido){
        if(!this.pedidos.contains(pedido)){
            this.pedidos.add(pedido);
            return true;
        }
        return false;
    }

}
