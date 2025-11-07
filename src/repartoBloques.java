public class repartoBloques implements Runnable {
    private int ID_HILO;
    private int unidades;
    private int hilos;
    private int BLOCK_SIZE;
    private int VUELTA_INICIO;
    private int VUELTA_FIN;
    private int num;

    public repartoBloques(int idHilo, int unidades, int hilos) {
        if (hilos <= 0) {
            throw new IllegalArgumentException("El numero de hilos tiene que ser mayor a 0!");
        }

        this.ID_HILO = idHilo;
        this.unidades = unidades;
        this.hilos = hilos;

        this.BLOCK_SIZE = unidades / hilos;
        this.VUELTA_INICIO = BLOCK_SIZE * ID_HILO;

        if (ID_HILO == hilos - 1) {
            VUELTA_FIN = unidades;
        } else {
            VUELTA_FIN = VUELTA_INICIO + BLOCK_SIZE;
        }
    }

    @Override
    public void run() {
        for (int i = VUELTA_INICIO; i < VUELTA_FIN ; i+= BLOCK_SIZE) {
            num = i;
            System.out.println("Soy el hilo: "+ID_HILO+" digo el num: "+num+" y su cuadrado es: "+(num*num));
        }
    }
}
