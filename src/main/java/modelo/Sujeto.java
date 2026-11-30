/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author katherine
 */
public interface Sujeto {

    void agregarObservador(Observador observador);

    void quitarObservador(Observador observador);

    void notificarObservadores();
}
