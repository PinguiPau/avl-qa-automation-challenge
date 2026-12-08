package com.avl.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

// Clase base para las acciones comunes de las pantallas.
public abstract class BasePage {

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    // Recibe el driver y configura la espera explicita.
    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
    }

    // Espera hasta que el elemento sea visible.
    protected WebElement waitForVisibility(By locator) {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            );
        } catch (TimeoutException e) {
            captureEvidence(locator);
            throw e;
        }
    }

    // Espera hasta que el elemento permita hacer clic.
    protected void click(By locator) {
        try {
            wait.until(
                    ExpectedConditions.elementToBeClickable(locator)
            ).click();
        } catch (TimeoutException e) {
            captureEvidence(locator);
            throw e;
        }
    }

    // Limpia el campo e ingresa el texto.
    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Obtiene el texto de un elemento visible.
    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    // Captura evidencias cuando ocurre un error de espera.
    private void captureEvidence(By locator) {

        Path directory = Path.of("target", "evidence");
        String fileName = "timeout-" + UUID.randomUUID();

        // Crea la carpeta de evidencias.
        try {
            Files.createDirectories(directory);
        } catch (Exception e) {
            System.err.println(
                    "Error al crear carpeta de evidencias: " + e.getMessage()
            );
            return;
        }

        // Guarda la captura de pantalla.
        try {
            Files.write(
                    directory.resolve(fileName + ".png"),
                    driver.getScreenshotAs(OutputType.BYTES)
            );
        } catch (Exception e) {
            System.err.println(
                    "Error al capturar pantalla: " + e.getMessage()
            );
        }

        // Guarda la estructura XML de la interfaz.
        try {
            Files.writeString(
                    directory.resolve(fileName + ".xml"),
                    driver.getPageSource()
            );
        } catch (Exception e) {
            System.err.println(
                    "Error al obtener XML: " + e.getMessage()
            );
        }

        // Guarda la informacion de la pantalla actual.
        try {
            String information =
                    "Localizador: " + locator + "\n" +
                            "Paquete: " + driver.getCurrentPackage() + "\n" +
                            "Actividad: " + driver.currentActivity();

            Files.writeString(
                    directory.resolve(fileName + ".txt"),
                    information
            );
        } catch (Exception e) {
            System.err.println(
                    "Error al obtener informacion: " + e.getMessage()
            );
        }

        System.out.println(
                "Diagnostico disponible en: " + directory.toAbsolutePath()
        );
    }
}