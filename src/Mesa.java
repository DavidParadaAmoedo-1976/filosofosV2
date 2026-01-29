public class Mesa {

    private int cont = 1;
    private int[] estado;
    private int[] intentosFallidos;
    private int n;

    public static final int PENSANDO = 0;
    public static final int COMIENDO = 2;

    public Mesa(int n) {
        this.n = n;
        estado = new int[n];
        intentosFallidos = new int[n];
    }

    private int izq(int i) {
        return (i + n - 1) % n;
    }

    private int der(int i) {
        return (i + 1) % n;
    }

    public synchronized void coger(int i) throws InterruptedException {

        while (estado[izq(i)] == COMIENDO || estado[der(i)] == COMIENDO) {

            // CADA VEZ que no puede comer, lo contamos
            intentosFallidos[i]++;

            wait();
        }

        estado[i] = COMIENDO;
        System.out.println(cont + ".- Filósofo " + (i + 1) + " comiendo");
        cont++;
    }

    public synchronized void soltar(int i) {
        estado[i] = PENSANDO;
        System.out.println(cont + ".- Filósofo " + (i + 1) + " pensando");
        cont++;
        notifyAll();
    }

    // Para ver los resultados
    public void mostrarEstadisticas() {
        System.out.println("\n--- Intentos fallidos por filósofo ---");
        for (int i = 0; i < n; i++) {
            System.out.println(
                "Filósofo " + (i + 1) + " no pudo comer " + intentosFallidos[i] + " veces"
            );
        }
    }
}


