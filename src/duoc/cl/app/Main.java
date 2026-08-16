package duoc.cl.app;



import duoc.cl.models.Pedido;
import duoc.cl.models.PedidoComida;
import duoc.cl.models.PedidoEncomienda;
import duoc.cl.models.PedidoExpress;

import java.util.ArrayList;

public class Main {
    public static  void main(String[] args) {
        ArrayList<Pedido> pedidos = new ArrayList<>();
        PedidoComida comida = new PedidoComida("00001a" , "Juan Perez" , "Santiago Centro");
        comida.setRestaurante("Los Buenos Pollos");
        comida.setRepartidorPrioritario(true);

        PedidoEncomienda encomienda = new PedidoEncomienda("002b" ,"Cristian Gonzales" , "La Granja");
        encomienda.setPeso(9.5);
        encomienda.setVolumen(0.9);

        PedidoExpress express = new PedidoExpress("0000ab", "Juan Gonzales", "Pudahuel");
        express.setTienda("Almacenes Paris");
        express.setDistancia(4.5);
        express.setHoralimite(2);

        pedidos.add(comida);
        pedidos.add(encomienda);
        pedidos.add(express);

        for(Pedido pedido : pedidos ) {
            System.out.println("------------------------------------");
            System.out.println("ID Pedido: " + pedido.getIdPedido());
            System.out.println("Cliente: " + pedido.getCliente());
            System.out.println("Dirección: " + pedido.getDireccion());



            pedido.asignaRepartidor();



        }
        System.out.println("----Sobrecarga----");

        comida.asignaRepartidor("Alberto Perez");
        encomienda.asignaRepartidor("Maria Rojas");
        express.asignaRepartidor("Esteban Andrade");


    }
}
