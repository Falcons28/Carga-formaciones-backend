package com.dn.formaciones.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateUtils {


    public static LocalDateTime parseFechaHora(String raw) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yy, h:mm:ss a")
                .withLocale(Locale.US); // asegura que entienda AM/PM
        return LocalDateTime.parse(raw, formatter);
    }

}
