package practica06;

import java.util.concurrent.ThreadLocalRandom;

public class DocenteWorker implements Runnable {

    private final int idDocente;
    private final RegistroCurso registro;

    public DocenteWorker(int idDocente, RegistroCurso registro) {
        this.idDocente = idDocente;
        this.registro = registro;
    }

    @Override
    public void run() {
        RegistroCurso.ActaDocente acta = registro.obtenerActa(idDocente);

        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;
        double sumaPromedios = 0.0;

        for (int est = 0; est < RegistroCurso.NUM_ESTUDIANTES; est++) {
            double sumaNotas = 0.0;

            for (int n = 0; n < RegistroCurso.NUM_NOTAS; n++) {
                double nota = redondear(ThreadLocalRandom.current().nextDouble(0.0, 10.0));

                if (nota <= 2.0) {
                    acta.recuperaciones[est]++;
                    nota = redondear(ThreadLocalRandom.current().nextDouble(2.1, 10.0));
                }

                acta.notas[est][n] = nota;
                sumaNotas += nota;
            }

            double promedio = redondear((sumaNotas / RegistroCurso.NUM_NOTAS) * 10.0);
            acta.promedios[est] = promedio;
            sumaPromedios += promedio;

            EstadoAcademico estado = EstadoAcademico.desdePromedio(promedio);
            acta.estados[est] = estado;

            switch (estado) {
                case APROBADO -> aprobados++;
                case SUSPENSO -> suspensos++;
                case REPROBADO -> reprobados++;
            }
        }

        acta.promedioTotal = redondear(sumaPromedios / RegistroCurso.NUM_ESTUDIANTES);
        acta.porcentajeAprobados = (aprobados * 100.0) / RegistroCurso.NUM_ESTUDIANTES;
        acta.porcentajeSuspensos = (suspensos * 100.0) / RegistroCurso.NUM_ESTUDIANTES;
        acta.porcentajeReprobados = (reprobados * 100.0) / RegistroCurso.NUM_ESTUDIANTES;
    }

    private double redondear(double valor) {
        return Math.round(valor * 10.0) / 10.0;
    }
}