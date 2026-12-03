package Ejercicio1;

public class Taquilla {
    private int inventario;
    private boolean disponible = false;

    public Taquilla() {
        this.inventario = 20;

    }

    public synchronized void comprarEntradas(String cliente, int cantidad) {

        while(disponible) {
            try{
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (cantidad <= inventario) {
            inventario -= cantidad;
            System.out.println(cliente + " ha comprado " + cantidad + " entradas. Entradas restantes: " + inventario);
        } else {
            System.out.println(cliente + " no puede comprar " + cantidad + " entradas. Entradas restantes: " + inventario);
        }
        disponible = true;
        notifyAll();
    }
}
