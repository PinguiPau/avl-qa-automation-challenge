package com.avl.qa.base;

import com.avl.qa.config.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.net.MalformedURLException;

// Clase base para gestionar las sesiones de prueba.
public abstract class BaseTest {

    protected AndroidDriver driver;

    // Inicia una sesión antes de cada prueba.
    @BeforeEach
    public void setUp() throws MalformedURLException {
        driver = DriverFactory.createDriver();
    }

    // Cierra la sesión después de cada prueba.
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}