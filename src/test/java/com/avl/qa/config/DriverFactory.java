package com.avl.qa.config;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URI;

// Configuración y creación del driver de Appium
public class DriverFactory {

    public static AndroidDriver createDriver()
            //	Declara una posible excepción relacionada con la URL
            throws MalformedURLException {

        // Configuración de las capacidades
        UiAutomator2Options options = new UiAutomator2Options();

        // Configuración del dispositivo y motor de automatización
        options.setPlatformName("Android");
        options.setDeviceName("Android Emulator");
        options.setAutomationName("UiAutomator2");

        // Identificación de la aplicación y actividad inicial
        options.setAppPackage("com.saucelabs.mydemoapp.android");
        options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        // Permite restablecer el estado de la aplicación
        options.setNoReset(false);

        // Conexión con el servidor de Appium
        return new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
                options
        );
    }
}