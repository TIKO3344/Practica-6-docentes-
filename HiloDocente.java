package modelo;

public class HiloDocente extends Thread {
    private int numDocente;
    private GestorCalificaciones gestor;
    private StringBuilder salidaTotal;

    public HiloDocente(int numDocente, GestorCalificaciones gestor, StringBuilder salidaTotal) {
        super("Hilo-Docente-" + numDocente);
        this.numDocente = numDocente;
        this.gestor = gestor;
        this.salidaTotal = salidaTotal;
    }

    public String obtenerEstado(double promedio) {
        if (promedio >= 70) {
            return "APROBADO";
        } else if (promedio >= 65 && promedio < 70) {
            return "SUSPENSO";
        } else {
            return "REPROBADO";
        }
    }

    @Override
    public void run() {
        double[][] notas = gestor.getNotasDocente(numDocente);
        double sumaPromediosCurso = 0;
        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;

        StringBuilder sb = new StringBuilder();
        sb.append("====================================================================================\n");
        sb.append("DOCENTE ").append(numDocente).append("\n\n");
        sb.append(String.format("%-14s %-7s %-7s %-7s %-7s %-7s %-7s %-7s %-7s %-7s %-7s %-9s %-10s\n",
                "ESTUDIANTE", "N1", "N2", "N3", "N4", "N5", "N6", "N7", "N8", "N9", "N10", "PROMEDIO", "ESTADO"));

        for (int i = 0; i < 30; i++) {
            double sumaNotas = 0;
            for (int j = 0; j < 10; j++) {
                sumaNotas += notas[i][j];
            }

            double promedio = Math.round(sumaNotas * 10.0) / 10.0;
            String estado = obtenerEstado(promedio);

            sumaPromediosCurso += promedio;
            if (estado.equals("APROBADO")) {
                aprobados++;
            } else if (estado.equals("SUSPENSO")) {
                suspensos++;
            } else {
                reprobados++;
            }

            sb.append(String.format("%-14s ", "estudiante" + (i + 1)));
            for (int j = 0; j < 10; j++) {
                sb.append(String.format("%-7.1f ", notas[i][j]));
            }
            sb.append(String.format("%-9.1f %-10s\n", promedio, estado));
        }

        double promedioTotal = sumaPromediosCurso / 30.0;
        double porcApr = (aprobados * 100.0) / 30.0;
        double porcSus = (suspensos * 100.0) / 30.0;
        double porcRep = (reprobados * 100.0) / 30.0;

        sb.append(String.format("\nPromedio total:   %.1f/100\n", promedioTotal));
        sb.append(String.format("%% de Aprobados:   %.1f%%\n", porcApr));
        sb.append(String.format("%% de Suspensos:   %.1f%%\n", porcSus));
        sb.append(String.format("%% de Reprobados:  %.1f%%\n\n", porcRep));

        System.out.print(sb.toString());
        salidaTotal.append(sb.toString());
    }
}