/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzeria;

import java.util.ArrayList;
import pedido.Pedido;
import pedido.PedidoOnLine;
import pizzeria.Cliente;
import pizzeria.Item;

/**
 *
 * @author martin
 */
public class Pizzeria {
    
    private String nombre;
    private ArrayList<Cliente> clientes;
    private ArrayList<Item> items;
    private ArrayList<Pedido> pedidos;

    public Pizzeria() {
        this.nombre = "Default name.";
        this.clientes = new ArrayList<>();
        this.items = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public Cliente getCliente(int index) {
        return this.clientes.get(index);
    }
    
    public Item getItem(int index) {
        return this.items.get(index);
    }
    
    public boolean addCliente(Cliente cliente) {
        if (!this.clientes.contains(cliente)) {
            this.clientes.add(cliente);
            return true; 
        }
        return false;
    }
    
    public boolean addItem(Item item) {
        if (!this.items.contains(item)) {
            this.items.add(item);
            return true; 
        }
        return false;
    }
    
    public boolean addPedido(Pedido pedido) {
        if (!this.pedidos.contains(pedido)) {
            this.pedidos.add(pedido);
            pedido.getCliente().addPedido(pedido);
            return true;
        }
        return false;
    }
    
    // ----------------------------------------------------
    // Método principal del ejercicio
    // ----------------------------------------------------
        public int calcProdMasVendidoCliente(int numCliente) {
    Cliente persona = this.clientes.get(numCliente);

    ArrayList<Integer> indicesCatalogo = new ArrayList<>(); // índices en this.items
    ArrayList<Integer> cantidades = new ArrayList<>();

    // Recorremos TODOS los pedidos del cliente
    for (Pedido pedido : persona.getPedidos()) {
        for (Item item : pedido.getItems()) {
            // buscar índice del item en el catálogo global (this.items)
            int idxCatalogo = this.items.indexOf(item);

            // seguridad: si por alguna razón no coincide por referencia, buscar por nombre
            if (idxCatalogo == -1) {
                for (int k = 0; k < this.items.size(); k++) {
                    if (this.items.get(k).getNombre().equals(item.getNombre())) {
                        idxCatalogo = k;
                        break;
                    }
                }
            }

            if (idxCatalogo == -1) {
                // si no está en el catálogo, lo ignoramos
                continue;
            }

            int pos = indicesCatalogo.indexOf(idxCatalogo);
            if (pos == -1) {
                indicesCatalogo.add(idxCatalogo);
                cantidades.add(1);
            } else {
                cantidades.set(pos, cantidades.get(pos) + 1);
            }
        }
    }

    // Si no se encontraron productos -> retorno -1 (sin imprimir aquí)
    if (indicesCatalogo.isEmpty()) {
        return -1;
    }

    // Buscar índice del producto más vendido (en arrays paralelos)
    int max = cantidades.get(0);
    int posMax = 0;
    for (int i = 1; i < cantidades.size(); i++) {
        if (cantidades.get(i) > max) {
            max = cantidades.get(i);
            posMax = i;
        }
    }

    // Retornar el índice dentro de this.items (catálogo global)
    return indicesCatalogo.get(posMax);
}
}