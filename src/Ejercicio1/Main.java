package Ejercicio1;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Taquilla taquilla = new Taquilla(20);

        Thread cliente1 = new Thread(new Compra("Cliente1", taquilla));
        Thread cliente2 = new Thread(new Compra("Cliente2", taquilla));
        Thread cliente3 = new Thread(new Compra("Cliente3", taquilla));
        Thread cliente4 = new Thread(new Compra("Cliente4", taquilla));
        Thread cliente5 = new Thread(new Compra("Cliente5", taquilla));
        Thread cliente6 = new Thread(new Compra("Cliente6", taquilla));


        cliente1.start();
        cliente2.start();
        cliente3.start();
        cliente4.start();
        cliente5.start();
        cliente6.start();

    }
}
