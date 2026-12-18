package practica06;

public enum EstadoAcademico {
    APROBADO,
    SUSPENSO,
    REPROBADO;

    public static EstadoAcademico desdePromedio(double promedio) {
        if (promedio >= 70.0) {
            return APROBADO;
        }
        if (promedio >= 65.0) {
            return SUSPENSO;
        }
        return REPROBADO;
    }
}