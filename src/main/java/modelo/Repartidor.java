/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author katherine
 */
public class Repartidor implements Observador{
    private final List<String> historial = new ArrayList<>();

    @Override
    public void actualizar(Pedido pedido) {
        historial.add(pedido.getEstado());
    }

    @Override
    public String getNombre() {
        return  "Repartidos";
        
    }

    @Override
    public List<String> getHistorial() {
        return historial;
    }
    
}
