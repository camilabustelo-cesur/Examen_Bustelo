package Ejercicio1;

import java.util.Random;

public class Compra implements Runnable{
    private String cliente;
    private int cantidad = new Random().nextInt(4) + 2;
    private Taquilla taquilla;



    @Override
    public void run() {
        taquilla.comprarEntradas(cliente, cantidad);
    }
}
