package practica06;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        RegistroCurso registro = new RegistroCurso();
        Thread[] hilosDocentes = new Thread[RegistroCurso.NUM_DOCENTES];

        for (int i = 0; i < RegistroCurso.NUM_DOCENTES; i++) {
            int idDocente = i + 1;
            hilosDocentes[i] = new Thread(new DocenteWorker(idDocente, registro), "Docente-" + idDocente);
            hilosDocentes[i].start();
        }

        for (Thread hilo : hilosDocentes) {
            hilo.join();
        }

        for (int idDocente = 1; idDocente <= RegistroCurso.NUM_DOCENTES; idDocente++) {
            registro.imprimirActaSincronizada(registro.obtenerActa(idDocente));
        }
    }
}