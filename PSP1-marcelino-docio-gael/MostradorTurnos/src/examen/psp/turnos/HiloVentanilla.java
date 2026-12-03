package examen.psp.turnos;

public class HiloVentanilla implements Runnable {
    private final MostradorTurnos mostrador;

    public HiloVentanilla(MostradorTurnos mostrador) {
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int turno = mostrador.atenderTurno();
                if (turno == -1) break;
                System.out.println(Thread.currentThread().getName() + " espera de turno " + turno);
                Thread.sleep(8); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
