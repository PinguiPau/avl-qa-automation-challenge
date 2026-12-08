package com.avl.qa.tests;

import com.avl.qa.utils.TestDataReader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Verifica la lectura de los datos de prueba.
public class TestDataReaderTest {

    // Valida la lectura de claves existentes.
    @Test
    public void verifyExistingData() {

        String username = TestDataReader.get("login.valid.username");
        String product = TestDataReader.get("product.name");

        assertEquals("bod@example.com", username);
        assertEquals("Sauce Labs Backpack", product);

        System.out.println("Usuario: " + username);
        System.out.println("Producto: " + product);
    }

    // Valida el comportamiento ante una clave inexistente.
    @Test
    public void verifyNonExistingData() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> TestDataReader.get("usuario.inexistente")
        );

        assertEquals(
                "Clave no encontrada: usuario.inexistente",
                exception.getMessage()
        );
    }
}