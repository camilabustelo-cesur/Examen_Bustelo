# Examen Programación Multihilos 
## Camila Bustelo

## Ejercicio 1:
Para desarrollar el ejercicio 1 se utilizaron 3 clases: Compra, taquilla y Main. 
La clase compra implementa runnable, contiene los atributos de la compra, como el nombre del cliente, el número de entradas y el precio total. Además, tiene un método run() que simula la compra de entradas y actualiza el estado de la taquilla.
La clase taquilla contiene los atributos de la taquilla, como el número de entradas disponibles y el precio por entrada. Además, tiene métodos para realizar la compra de entradas y actualizar el estado de la taquilla.
Finalmente main es la clase principal que crea los objetos de la clase taquilla y las compras, y ejecuta los hilos correspondientes para simular la compra de entradas por parte de varios clientes.

## Ejercicio 2:
El ejercicio 2 debe usar las clases MostradorPedido, con los métodos necesarios para validar el estado de la recepción, y la clase Main, que es la clase principal que crea los objetos de la clase MostradorPedido y ejecuta los hilos correspondientes para simular la recepción de pedidos por parte de varios clientes.

## Ejercicio 3:
Para desarrollar el ejercicio 3 se usaron el cliente y el servidor.
El Servidor UDP contiene un socket que escucha en un puerto específico y espera recibir mensajes de los clientes. Cuando recibe un mensaje, lo procesa y envía una respuesta al cliente.
El Cliente UDP contiene un socket que se conecta al servidor y envía mensajes. Luego espera la respuesta del servidor y la muestra en pantalla.
