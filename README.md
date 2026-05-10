# ChatAsincrono
El proyecto consiste en un chat asíncrono punto a punto utilizando Sockets TCP en Java. Para lograr que el servidor y el cliente puedan enviar y recibir mensajes simultáneamente sin quedarse bloqueados, se han utilizado hilos (Threads) independientes en cada extremo: un hilo dedicado exclusivamente a enviar datos y otro a recibirlos.
