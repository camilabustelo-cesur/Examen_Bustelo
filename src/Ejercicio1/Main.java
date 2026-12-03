package Ejercicio1;

public class Main {
    public static void main(String[] args) throws InterruptedException {


        Thread cliente1 = new Thread(new Compra());
        Thread cliente2 = new Thread(new Compra());
        Thread cliente3 = new Thread(new Compra());
        Thread cliente4 = new Thread(new Compra());
        Thread cliente5 = new Thread(new Compra());
        Thread cliente6 = new Thread(new Compra());


        cliente1.start();
        cliente2.start();
        cliente3.start();
        cliente4.start();
        cliente5.start();
        cliente6.start();

    }
}
