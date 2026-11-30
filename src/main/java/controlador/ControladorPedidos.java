/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.LinkedHashMap;
import java.util.Map;
import modelo.Bodega;
import modelo.Cliente;
import modelo.Observador;
import modelo.Pedido;
import modelo.Repartidor;
import vista.VentanaSeguimiento;

/**
 *
 * @author katherine
 */
public class ControladorPedidos {

    private static final int CLIENTE = 0;
    private static final int BODEGA = 1;
    private static final int REPARTIDOR = 2;

    private final VentanaSeguimiento vista;
    private final Map<String, Pedido> pedidos = new LinkedHashMap<>();
    private final Map<String, Observador[]> observadores = new LinkedHashMap<>();
    private Pedido seleccionado;

    public ControladorPedidos(VentanaSeguimiento vista) {
        this.vista = vista;
        cargarPedidos();
        this.vista.setControlador(this);
        seleccionarPedido();
    }

 
    private void cargarPedidos() {
        for (String codigo : new String[]{"PED-001", "PED-002"}) {
            Pedido pedido = new Pedido(codigo);
            Observador[] obs = {new Cliente(), new Bodega(), new Repartidor()};
            for (Observador o : obs) {
                pedido.agregarObservador(o);
            }
            pedidos.put(codigo, pedido);
            observadores.put(codigo, obs);
        }
    }

 
    public void seleccionarPedido() {
        seleccionado = pedidos.get(vista.getPedidoElegido());
        refrescarVista();
    }

    public void cambiarSuscripcion(int indice, boolean marcado) {
        Observador o = observadores.get(seleccionado.getCodigo())[indice];
        if (marcado) {
            seleccionado.agregarObservador(o);
        } else {
            seleccionado.quitarObservador(o);
        }
    }

    public void suscripcionCliente(boolean marcado) {
        cambiarSuscripcion(CLIENTE, marcado);
    }

    public void suscripcionBodega(boolean marcado) {
        cambiarSuscripcion(BODEGA, marcado);
    }

    public void suscripcionRepartidor(boolean marcado) {
        cambiarSuscripcion(REPARTIDOR, marcado);
    }
    
    public void actualizarEstado() {
        seleccionado.cambiarEstado(vista.getNuevoEstado());
        refrescarVista();
    }

    private void refrescarVista() {
        Observador[] observador = observadores.get(seleccionado.getCodigo());
        vista.mostrarEstado(seleccionado.getEstado());
        vista.mostrarSuscripciones(seleccionado.estaSuscrito(observador[CLIENTE]),seleccionado.estaSuscrito(observador[BODEGA]),seleccionado.estaSuscrito(observador[REPARTIDOR]));
        vista.mostrarHistoriales(observador[CLIENTE].getHistorial(),observador[BODEGA].getHistorial(),observador[REPARTIDOR].getHistorial());
        
    }
}
