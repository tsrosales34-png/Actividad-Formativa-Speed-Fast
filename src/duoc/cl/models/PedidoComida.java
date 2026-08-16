package duoc.cl.models;

public class PedidoComida extends Pedido {

    private String Restaurante;
    private int tiempoPreparacion;
    private boolean repartidorPrioritario;

    public PedidoComida(String idPedido, String cliente, String direccion) {
        super(idPedido, cliente, direccion);
    }

    public String getRestaurante() {
        return Restaurante;
    }

    public void setRestaurante(String restaurante) {
        Restaurante = restaurante;
    }

    public boolean isRepartidorPrioritario() {
        return repartidorPrioritario;
    }

    public void setRepartidorPrioritario(boolean repartidorPrioritario) {
        this.repartidorPrioritario = repartidorPrioritario;
    }

    public int getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(int tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    @Override
    public void asignaRepartidor() {
        System.out.println("----Asignando Repartidor----");
        if (repartidorPrioritario) {
            System.out.println("Repaqrtidor Prioritario asignado");

        } else {
            System.out.println("Repartidor normal Asignado");
        }

    }

    public void asignaRepartidor(String nombreRepartidor) {

        if (repartidorPrioritario) {
            System.out.println("Repartidor Prioritario Solicitado");

        } else {
            System.out.println("Repartidor normal Solicitado");


        }


    }
}







