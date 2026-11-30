/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author katherine
 */
public interface Observador {
    void actualizar(Pedido pedido);
    String getNombre();
    List<String> getHistorial();
}
