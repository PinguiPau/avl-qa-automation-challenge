package com.avl.qa.tests;

import com.avl.qa.base.BaseTest;
import com.avl.qa.pages.LoginPage;
import com.avl.qa.pages.MenuPage;
import com.avl.qa.utils.TestDataReader;
import com.avl.qa.pages.CatalogPage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Pruebas funcionales de autenticacion.
public class LoginTest extends BaseTest {

    private MenuPage menuPage;
    private LoginPage loginPage;
    private CatalogPage catalogPage;

    // Inicializa las paginas y abre el formulario.
    @BeforeEach
    public void prepareLogin() {
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
        catalogPage = new CatalogPage(driver);

        menuPage.openMenu();
        menuPage.selectLogin();
    }

    // Valida el inicio de sesion exitoso.
    @Test
    @DisplayName("MOB-001 - Inicio de sesion exitoso")
    public void successfulLogin() {

        String username = TestDataReader.get("login.valid.username");
        String password = TestDataReader.get("login.valid.password");

        loginPage.login(username, password);

        assertEquals(
                "Products",
                catalogPage.getCatalogTitle(),
                "El catalogo de productos debe estar visible"
        );

        menuPage.openMenu();

        assertTrue(
                menuPage.isLogoutVisible(),
                "La opcion Log Out debe estar disponible"
        );
    }

    // Valida el inicio de sesion con un usuario bloqueado.
    @Test
    @DisplayName("MOB-002 - Inicio de sesion con usuario bloqueado")
    public void lockedUserLogin() {

        String username = TestDataReader.get("login.locked.username");
        String password = TestDataReader.get("login.locked.password");
        String expectedError = TestDataReader.get("login.error.locked");

        loginPage.login(username, password);

        assertEquals(
                expectedError,
                loginPage.getPasswordError(),
                "El mensaje de usuario bloqueado no coincide"
        );
    }

    // Valida el inicio de sesion con campos vacios.
    @Test
    @DisplayName("MOB-003 - Inicio de sesion con campos vacios")
    public void emptyFieldsLogin() {

        String expectedError =
                TestDataReader.get("login.error.empty.username");

        loginPage.clickLogin();

        assertEquals(
                expectedError,
                loginPage.getUsernameError(),
                "El mensaje de usuario obligatorio no coincide"
        );
    }
}