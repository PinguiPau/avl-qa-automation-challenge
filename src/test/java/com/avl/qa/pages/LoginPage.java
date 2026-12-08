package com.avl.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

// Representa la pantalla de inicio de sesion.
public class LoginPage extends BasePage {

    // Prefijo de los identificadores de la aplicacion.
    private static final String ID_PREFIX =
            "com.saucelabs.mydemoapp.android:id/";

    // Selectores del formulario de autenticacion.
    private final By usernameInput = By.id(ID_PREFIX + "nameET");
    private final By passwordInput = By.id(ID_PREFIX + "passwordET");
    private final By loginButton = By.id(ID_PREFIX + "loginBtn");

    // Selectores de los mensajes de error.
    private final By usernameError = By.id(ID_PREFIX + "nameErrorTV");
    private final By passwordError = By.id(ID_PREFIX + "passwordErrorTV");

    // Inicializa la pagina con el driver existente.
    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    // Ingresa el nombre de usuario.
    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    // Ingresa la contrasena.
    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    // Presiona el boton de inicio de sesion.
    public void clickLogin() {
        click(loginButton);
    }

    // Ejecuta el flujo de autenticacion.
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Obtiene el mensaje de error del usuario.
    public String getUsernameError() {
        return getText(usernameError);
    }

    // Obtiene el mensaje de error de la contrasena.
    public String getPasswordError() {
        return getText(passwordError);
    }
}