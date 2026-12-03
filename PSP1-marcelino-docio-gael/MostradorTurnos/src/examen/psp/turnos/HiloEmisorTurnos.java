package examen.psp.turnos;

public class HiloEmisorTurnos implements Runnable {
    private final MostradorTurnos mostrador;
    private final int cantidad;

    public HiloEmisorTurnos(MostradorTurnos mostrador, int cantidad) {
        this.mostrador = mostrador;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < cantidad; i++) {
                int turno = mostrador.emitirTurno();
                System.out.println(Thread.currentThread().getName() + " el turno es " + turno);
                Thread.sleep(5); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            mostrador.terminarEmisor();
        }
    }
}
