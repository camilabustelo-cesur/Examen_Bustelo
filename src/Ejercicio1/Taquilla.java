package Ejercicio1;

public class Taquilla {
    public int inventario;
    private boolean disponible = false;

    public Taquilla(int inventario) {
        this.inventario = inventario;
    }

    public synchronized void comprarEntradas(String cliente, int cantidad) {

        if (cantidad <= inventario) {
            inventario -= cantidad;
            System.out.println(cliente + " ha comprado " + cantidad + " entradas. Entradas restantes: " + inventario);
            return;
        } else {
            System.out.println(cliente + " no puede comprar " + cantidad + " entradas. Entradas restantes: " + inventario);
        }
    }
}
