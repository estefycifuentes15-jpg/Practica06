package practica06;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

public class RegistroCurso {

    public static final int NUM_DOCENTES = 5;
    public static final int NUM_ESTUDIANTES = 30;
    public static final int NUM_NOTAS = 10;

    private final ReentrantLock lock = new ReentrantLock(true);
    private final ActaDocente[] actas = new ActaDocente[NUM_DOCENTES];
    private final List<String> bitacoraRecuperaciones = new ArrayList<>();

    public static class ActaDocente {
        public final int idDocente;
        public final double[][] notas = new double[NUM_ESTUDIANTES][NUM_NOTAS];
        public final double[] promedios = new double[NUM_ESTUDIANTES];
        public final EstadoAcademico[] estados = new EstadoAcademico[NUM_ESTUDIANTES];
        public final int[] recuperaciones = new int[NUM_ESTUDIANTES];
        public double promedioTotal;
        public double porcentajeAprobados;
        public double porcentajeSuspensos;
        public double porcentajeReprobados;

        public ActaDocente(int idDocente) {
            this.idDocente = idDocente;
        }
    }

    public RegistroCurso() {
        for (int i = 0; i < NUM_DOCENTES; i++) {
            actas[i] = new ActaDocente(i + 1);
        }
    }

    public ActaDocente obtenerActa(int idDocente) {
        return actas[idDocente - 1];
    }

    public void registrarRecuperacion(int idDocente, int indiceEstudiante, int indiceNota, double notaAnterior, double notaNueva) {
        lock.lock();
        try {
            bitacoraRecuperaciones.add(String.format(
                    Locale.US,
                    "Docente %d | estudiante%d | N%d: %.1f (<=2) -> nuevo trabajo: %.1f",
                    idDocente, indiceEstudiante + 1, indiceNota + 1, notaAnterior, notaNueva
            ));
        } finally {
            lock.unlock();
        }
    }

    public void imprimirActaSincronizada(ActaDocente acta) {
        lock.lock();
        try {
            System.out.println("====================================================================================");
            System.out.printf(Locale.US, "DOCENTE %d%n", acta.idDocente);
            System.out.printf("%-13s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-6s %-9s %-10s %-4s%n",
                    "ESTUDIANTE", "N1", "N2", "N3", "N4", "N5", "N6", "N7", "N8", "N9", "N10", "PROMEDIO", "ESTADO", "REC");

            for (int i = 0; i < NUM_ESTUDIANTES; i++) {
                System.out.printf(Locale.US, "%-13s ", "estudiante" + (i + 1));
                for (int j = 0; j < NUM_NOTAS; j++) {
                    System.out.printf(Locale.US, "%-5.1f ", acta.notas[i][j]);
                }
                System.out.printf(Locale.US, "%-9.1f %-10s %-4d%n",
                        acta.promedios[i], acta.estados[i].name(), acta.recuperaciones[i]);
            }

            System.out.println("------------------------------------------------------------------------------------");
            System.out.printf(Locale.US, "Promedio total: %.1f/100%n", acta.promedioTotal);
            System.out.printf(Locale.US, "%% de Aprobados: %.1f%%%n", acta.porcentajeAprobados);
            System.out.printf(Locale.US, "%% de Suspensos: %.1f%%%n", acta.porcentajeSuspensos);
            System.out.printf(Locale.US, "%% de Reprobados: %.1f%%%n", acta.porcentajeReprobados);
            System.out.println();
        } finally {
            lock.unlock();
        }
    }

    public void imprimirResumenRecuperaciones() {
        lock.lock();
        try {
            System.out.println("================ BITACORA DE TRABAJOS DE RECUPERACION (NOTA <= 2) ================");
            if (bitacoraRecuperaciones.isEmpty()) {
                System.out.println("No se registraron notas <= 2.");
            } else {
                for (String entrada : bitacoraRecuperaciones) {
                    System.out.println(entrada);
                }
            }
        } finally {
            lock.unlock();
        }
    }
}