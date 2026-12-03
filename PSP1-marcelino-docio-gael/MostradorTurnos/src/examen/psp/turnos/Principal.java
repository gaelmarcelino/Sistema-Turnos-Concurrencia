package examen.psp.turnos;

public class Principal {
    public static void main(String[] args) throws InterruptedException {
        int numeroEmisores = 3;
        int numeroVentanillas = 2;
        int turnosPorEmisor = 10;

        long inicio = System.currentTimeMillis();
        MostradorTurnos mostrador = new MostradorTurnos(numeroEmisores);
        Thread[] hilos = new Thread[numeroEmisores + numeroVentanillas];

        for (int i = 0; i < numeroVentanillas; i++) {
            hilos[i] = new Thread(new HiloVentanilla(mostrador), "Ventanilla-" + (i + 1));
        }
        for (int i = 0; i < numeroEmisores; i++) {
            hilos[numeroVentanillas + i] = new Thread(
                    new HiloEmisorTurnos(mostrador, turnosPorEmisor), "Emisor-" + (i + 1));
        }

        for (Thread hilo : hilos) hilo.start();
        for (Thread hilo : hilos) hilo.join();

        System.out.println("TURNOS");
        System.out.println("Turnos emitidos: " + mostrador.getTurnosEmitidos());
        System.out.println("Turnos atendidos: " + mostrador.getTurnosAtendidos());
        System.out.println("Turnos pendientes: " + mostrador.getPendientes());
        System.out.println("Sin duplicados: " + mostrador.comprobarIntegridad());
        System.out.println("Tiempo: " + (System.currentTimeMillis() - inicio) + " ms");
        
    }
}
