package Ejercicio1;

import java.util.Random;

public class Compra implements Runnable{
    private String cliente;
    private int cantidad;
    private Taquilla taquilla;


    public Compra(String cliente, Taquilla taquilla) {
        this.cliente = cliente;
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        cantidad = new Random().nextInt(4) + 2;
        taquilla.comprarEntradas(cliente, cantidad);
    }
}
