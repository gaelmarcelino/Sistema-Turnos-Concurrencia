package examen.psp.turnos;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class MostradorTurnos {
    private int ultimoTurnoEmitido = 0;
    private int turnosAtendidos = 0;
    private int emisoresActivos;
    private final Queue<Integer> pendientes = new ArrayDeque<>();
    private final Set<Integer> atendidos = new HashSet<>();
    private boolean duplicados = false;

    public MostradorTurnos(int numeroEmisores) {
        if (numeroEmisores <= 0) throw new IllegalArgumentException("Deberia haber emisiones");
        emisoresActivos = numeroEmisores;
    }

    
    public synchronized int emitirTurno() {
        int turno = ++ultimoTurnoEmitido;
        pendientes.add(turno);
        notifyAll(); 
        return turno;
    }

    public synchronized int atenderTurno() throws InterruptedException {
        while (pendientes.isEmpty() && emisoresActivos > 0) {
            wait();
        }
        if (pendientes.isEmpty()) return -1;
        int turno = pendientes.remove();
        if (!atendidos.add(turno)) duplicados = true;
        turnosAtendidos++;
        return turno;
    }

    public synchronized void terminarEmisor() {
        emisoresActivos--;
        notifyAll(); 
    }

    public synchronized int getTurnosEmitidos() { return ultimoTurnoEmitido; }
    public synchronized int getTurnosAtendidos() { return turnosAtendidos; }
    public synchronized int getPendientes() { return pendientes.size(); }

    public synchronized boolean comprobarIntegridad() {
        if (duplicados || !pendientes.isEmpty() || emisoresActivos != 0 ||
                turnosAtendidos != ultimoTurnoEmitido || atendidos.size() != turnosAtendidos) {
            return false;
        }
        for (int i = 1; i <= ultimoTurnoEmitido; i++) {
            if (!atendidos.contains(i)) return false;
        }
        return true;
    }
}
