package duoc.cl.models;

public class PedidoExpress extends Pedido {

    private String Tienda;
    private double distancia;
    private int horalimite;

    public PedidoExpress(String idPedido, String cliente, String direccion) {
        super(idPedido, cliente, direccion);
    }

    public String getTienda() {
        return Tienda;
    }

    public void setTienda(String tienda) {
        Tienda = tienda;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public int getHoralimite() {
        return horalimite;
    }

    public void setHoralimite(int horalimite) {
        this.horalimite = horalimite;
    }

    @Override
    public void asignaRepartidor() {
        System.out.println("----Asignando Repartidor----");
        if (horalimite <= 2) {
            System.out.println("Repartidor Express");

        } else {
            System.out.println("Repartidor normal");
        }

    }

    public void asignaRepartidor(String nombreRepartidor) {;
        System.out.println("Repartidor" + nombreRepartidor);
        if (distancia <= 5) {
            System.out.println("Repartidor express para corta distancia");

        } else {
            System.out.println("Repartidor de larga distancia");


        }
    }
}
