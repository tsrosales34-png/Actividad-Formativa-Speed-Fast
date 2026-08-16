package duoc.cl.models;

import douc.cl.interfaces.Repartidor;

public abstract class Pedido implements Repartidor {

    private String idPedido;
    private String cliente;
    private String direccion;

    public Pedido(String idPedido, String cliente, String direccion) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.direccion = direccion;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public void asignaRepartidor() {
        System.out.println("---Designando Repartidor---");



        }
    public void asignaRepartidor (String nombreRepartidor){
        System.out.println("Nombre del repartidor: " +nombreRepartidor);
    }



}




