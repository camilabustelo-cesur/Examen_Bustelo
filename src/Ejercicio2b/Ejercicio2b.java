package Ejercicio2b;


class MostradorPedido {
    private int capacidadMaxima;
    private int capacidadActual;
    private boolean disponible;
    private int cantidadPedidos;
    private int totalPedidos;

    public MostradorPedido(int totalPedidos) {
        this.capacidadMaxima = 3;
        this.disponible = true;
        this.totalPedidos = totalPedidos;
    }

    public synchronized boolean getDisponible() {
        return disponible;
    }

    public synchronized void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public synchronized int getCantidadPedidos() {
        return cantidadPedidos;
    }

    public synchronized void setCantidadPedidos(int cantidadPedidos) {
        this.cantidadPedidos = cantidadPedidos;
    }





    public synchronized void recibirPedido(String pedido) {
        while (!disponible) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }}

            cantidadPedidos++;
            System.out.println("Entra pedido: | Mostrador "+capacidadActual+" Recibidos: "+cantidadPedidos);
            capacidadActual++;
            notifyAll();
            if (capacidadActual >= capacidadMaxima) {
                disponible = false;
            }
        }

        public synchronized  void prepararPedido(String pedido) {
            System.out.println("Sale pedido: | Mostrador "+capacidadActual+" Preparados: "+cantidadPedidos);
            capacidadActual--;
            cantidadPedidos--;
            notifyAll();
            if (capacidadActual < capacidadMaxima) {
                disponible = true;

        }}

}

class OperariosAlmacen implements Runnable {
    MostradorPedido mostradorPedido;

    OperariosAlmacen(MostradorPedido mostradorPedido) {
        this.mostradorPedido = mostradorPedido;
    }
    @Override
    public void run() {

        while (mostradorPedido.getDisponible()) {
            try {
                Thread.sleep(1000);
                System.out.println("Operario preparando pedido");
                mostradorPedido.prepararPedido("Pedido");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
    }
}}

class RecepcionPedido implements Runnable {
    private String nombre;
    private MostradorPedido mostrador;

    MostradorPedido mostradorPedido;

    public RecepcionPedido(String nombre, MostradorPedido mostrador) {
        this.nombre = nombre;
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        while (mostradorPedido.getDisponible()) {
            try {
                Thread.sleep(1000);
                System.out.println("Recepcionista recibiendo pedido");
                mostrador.recibirPedido("Pedido");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }}}

public class Ejercicio2b {
    public static void main(String[] args) {

        MostradorPedido mostrador = new MostradorPedido(12);

        Thread recepcion1 = new Thread(new RecepcionPedido("Recepcionista 1", mostrador));
        Thread recepcion2 = new Thread(new RecepcionPedido("Recepcionista 2", mostrador));
        Thread operario1 = new Thread(new OperariosAlmacen(mostrador));
        Thread operario2 = new Thread(new OperariosAlmacen(mostrador));

        recepcion1.start();
        recepcion2.start();
        operario1.start();
        operario2.start();

    }
}


