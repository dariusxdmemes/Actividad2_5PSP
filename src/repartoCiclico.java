public class repartoCiclico implements Runnable {
    private int id;
    private int cantidadTrabajo;
    private int nHilos;
    private int num;

    public repartoCiclico(int id, int cantidadTrabajo, int nHilos) {
        this.id = id;
        this.cantidadTrabajo = cantidadTrabajo;
        this.nHilos = nHilos;
    }

    @Override
    public void run() {
        for (int i = id; i < cantidadTrabajo ; i+= nHilos) {
            num++;
            System.out.println("Soy el hilo: "+id+" digo el num: "+num+" y su cuadrado es: "+(num*num));
        }
    }
}
