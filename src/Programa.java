public class Programa {

    public static void main(String[] args) throws InterruptedException {

        int N = 5;
        Mesa mesa = new Mesa(N);
        Filosofo[] filosofos = new Filosofo[N];

        for (int i = 0; i < N; i++) {
            filosofos[i] = new Filosofo(i, mesa);
            filosofos[i].start();
        }

        // Esperamos a que terminen todos
        for (int i = 0; i < N; i++) {
            filosofos[i].join();
        }

        mesa.mostrarEstadisticas();
    }
}

