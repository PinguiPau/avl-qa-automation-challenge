package com.avl.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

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
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Espera hasta que el elemento permita hacer clic.
    protected void click(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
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
}