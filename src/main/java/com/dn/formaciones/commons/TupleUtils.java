package com.dn.formaciones.commons;

import jakarta.persistence.Tuple;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TupleUtils {

    @SuppressWarnings("unchecked")
    public <T> T getValue(Tuple row, String column, Class<T> type) {
        Object value = row.get(column);
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (T) value;
        }
        if (type == Long.class && value instanceof Integer) {
            // Handle case where the value is an Integer but we expect a Long
            return type.cast(((Integer) value).longValue());
        }
        if (type == Integer.class && value instanceof Long) {
            // Handle case where the value is a Long but we expect an Integer
            return type.cast(((Long) value).intValue());
        }
        if (type == String.class && value instanceof Character) {
            // Handle case where the value is a Character but we expect a String
            return type.cast(String.valueOf(value));
        }
        if (type == LocalDateTime.class && value instanceof java.util.Date) {
            // Handle case where the value is a java.util.Date but we expect LocalDateTime
            return type.cast(
                    ((java.util.Date) value).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
        }

        throw new IllegalArgumentException(
                "No se puede convertir Column '" + column + "' is not of type " + type.getName());

    }

}
