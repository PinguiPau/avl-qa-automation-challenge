package com.avl.qa.utils;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

// Clase de utilidad para leer los datos de prueba.
public class TestDataReader {

    private static final Properties properties = new Properties();

    // Carga el archivo de datos de prueba.
    static {
        try (InputStream input = TestDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/mobile-test-data.properties")) {

            if (input == null) {
                throw new IllegalStateException("Archivo de datos no encontrado");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalStateException("Error al cargar los datos de prueba", e);
        }
    }

    // Obtiene el valor asociado a una clave.
    public static String get(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new IllegalArgumentException("Clave no encontrada: " + key);
        }

        return value;
    }
}