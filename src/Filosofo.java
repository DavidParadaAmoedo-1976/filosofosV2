import java.util.Random;

public class Filosofo extends Thread {

    public static final int TIEMPO_MINIMO = 10;
    public static final int TIEMPO_MAXIMO = 50;
    public static final int NUMERO_DE_VECES = 10;

    private int id;
    private Mesa mesa;
    Random rand = new Random();

    public Filosofo(int id, Mesa mesa) {
        this.id = id;
        this.mesa = mesa;
    }

    public void run() {
        try {
            for (int i = 0; i < NUMERO_DE_VECES; i++) {
                Thread.sleep(rand.nextInt(TIEMPO_MINIMO, TIEMPO_MAXIMO));
                mesa.coger(id);
                Thread.sleep(rand.nextInt(TIEMPO_MINIMO, TIEMPO_MAXIMO));
                mesa.soltar(id);
            }
        } catch (InterruptedException e) {
        }
    }
}

