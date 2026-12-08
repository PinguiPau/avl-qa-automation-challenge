package com.avl.qa.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

// Representa el menu de navegacion de la aplicacion.
public class MenuPage extends BasePage {

    // Selectores de los elementos del menu.
    private final By menuButton = AppiumBy.accessibilityId("View menu");
    private final By loginOption = AppiumBy.accessibilityId("Login Menu Item");
    private final By logoutOption = AppiumBy.accessibilityId("Logout Menu Item");

    // Inicializa la pagina con el driver existente.
    public MenuPage(AndroidDriver driver) {
        super(driver);
    }

    // Abre el menu de navegacion.
    public void openMenu() {
        click(menuButton);
    }

    // Selecciona la opcion de inicio de sesion.
    public void selectLogin() {
        click(loginOption);
    }

    // Verifica si la opcion de cerrar sesion esta visible.
    public boolean isLogoutVisible() {
        try {
            return waitForVisibility(logoutOption).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}