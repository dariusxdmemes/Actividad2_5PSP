import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce la cantidad total de trabajo (N): ");
        int cantidadTrabajo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Introduce el numero de hilos: (M): ");
        int nHilos = scanner.nextInt();
        scanner.nextLine();

        System.out.println("REPARTO CICLICO: ");
        Runnable tareaCiclo = new repartoCiclico(0, cantidadTrabajo, nHilos);
        Runnable tareaCiclo1 = new repartoCiclico(1, cantidadTrabajo, nHilos);
        Runnable tareaCiclo2 = new repartoCiclico(2, cantidadTrabajo, nHilos);
        Runnable tareaCiclo3 = new repartoCiclico(3, cantidadTrabajo, nHilos);
        tareaCiclo.run();
        tareaCiclo1.run();
        tareaCiclo2.run();
        tareaCiclo3.run();

        System.out.println("REPARTO POR BLOQUES: ");
        Runnable tareaBloque = new repartoBloques(0, cantidadTrabajo, nHilos);
        Runnable tareaBloque1 = new repartoBloques(1, cantidadTrabajo, nHilos);
        Runnable tareaBloque2 = new repartoBloques(2, cantidadTrabajo, nHilos);
        Runnable tareaBloque3 = new repartoBloques(3, cantidadTrabajo, nHilos);
        tareaBloque.run();
        tareaBloque1.run();
        tareaBloque2.run();
        tareaBloque3.run();

    }
}

