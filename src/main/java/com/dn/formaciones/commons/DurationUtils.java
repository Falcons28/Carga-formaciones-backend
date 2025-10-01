package com.dn.formaciones.commons;

public class DurationUtils {

    // Regex: opcional horas, opcional minutos, opcional segundos, en ese orden
    private static final String DURATION_REGEX = "^(\\d+ h)?(\\s*\\d+ min)?(\\s*\\d+ s)?$";

     //Verifica si una duración tiene el formato esperado (ej: "1 h 18 min 11 s")

    public static boolean isValidFormat(String duracion) {
        if (duracion == null) return false;
        String temp = duracion.replace("\u00A0", " ").trim(); // normalizar espacios raros
        return temp.matches(DURATION_REGEX);
    }

    public static int toMinutes(String duracion) {
        int horas = 0;
        int minutos = 0;
        int segundos = 0;

        //  quitar caracteres raros
        String temp = duracion.replace("\u00A0", " ").trim();

        if (temp.contains("h")) {
            String h = temp.substring(0, temp.indexOf("h")).replaceAll("\\D", "").trim();
            horas = Integer.parseInt(h);
            temp = temp.substring(temp.indexOf("h") + 1).trim();
        }

        if (temp.contains("min")) {
            String m = temp.substring(0, temp.indexOf("min")).replaceAll("\\D", "").trim();
            minutos = Integer.parseInt(m);
            temp = temp.substring(temp.indexOf("min") + 3).trim();
        }

        if (temp.contains("s")) {
            String s = temp.substring(0, temp.indexOf("s")).replaceAll("\\D", "").trim();
            if (!s.isEmpty()) {
                segundos = Integer.parseInt(s);
            }
        }

        int totalMinutos = horas * 60 + minutos;
        if (segundos >= 30) {
            totalMinutos += 1;
        }

        return totalMinutos;
    }
}
