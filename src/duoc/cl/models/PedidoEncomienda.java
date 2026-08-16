package duoc.cl.models;

public class PedidoEncomienda extends Pedido{

private double peso;
private double volumen;


    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getVolumen() {
        return volumen;
    }

    public void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    public PedidoEncomienda(String idPedido, String cliente, String direccion) {
        super(idPedido, cliente, direccion);


    }

   @Override
   public void asignaRepartidor() {
       System.out.println("----Asignando Repartidor----");
       if (peso >10 || volumen > 1)  {
           System.out.println("Repaqrtidor repartidor para carga pesada");

       } else {
           System.out.println("Repartidor para carga normal");
       }

   }

    public void asignaRepartidor(String nombreRepartidor) {
        System.out.println("Repartidor" + nombreRepartidor);
        if (peso >10 || volumen > 1) {
            System.out.println("Repartidor para carga pesada");

        } else {
            System.out.println("Repartidor normal Solicitado");


        }


    }


    }
