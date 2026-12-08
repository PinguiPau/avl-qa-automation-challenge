package com.avl.qa.tests;

import com.avl.qa.base.BaseTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Verifica la conexión con Appium y la aplicación
public class ConnectionTest extends BaseTest {

    @Test
    public void verifyConnection(){

        //Valida que exista una sesion de automatización
        assertNotNull(driver.getSessionId());

        //Valida que la aplicación correcta este activa
        assertEquals("com.saucelabs.mydemoapp.android", driver.getCurrentPackage());

        //Muestra la informacion de la sesion
        System.out.println("Session ID: " + driver.getSessionId());
        System.out.println("Package: " + driver.getCurrentPackage());
    }
}
