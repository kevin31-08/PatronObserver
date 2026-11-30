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
public class Pedido implements Sujeto{

    public static final String RECIBIDO = "Recibido";
    public static final String EN_PREPARACION = "En preparación";
    public static final String EN_CAMINO = "En camino";
    public static final String ENTREGADO = "Entregado";

    public static final String[] ESTADOS = {RECIBIDO, EN_PREPARACION, EN_CAMINO, ENTREGADO};

    private final String codigo;
    private String estado;
    private final List<Observador> observadores = new ArrayList<>();

    public Pedido(String codigo) {
        this.codigo = codigo;
        this.estado = RECIBIDO;
    }

    @Override
    public void agregarObservador(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void quitarObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (Observador o : new ArrayList<>(observadores)) {
            o.actualizar(this);
        }
    }

    public boolean estaSuscrito(Observador observador) {
        return observadores.contains(observador);
    }

    public boolean cambiarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.equals(estado)) {
            return false;
        }
        this.estado = nuevoEstado;
        notificarObservadores();
        return true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstado() {
        return estado;
    }
}
