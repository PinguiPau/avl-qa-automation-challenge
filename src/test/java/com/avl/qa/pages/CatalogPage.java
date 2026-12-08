package com.avl.qa.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

// Representa el catalogo de productos.
public class CatalogPage extends BasePage {

    // Prefijo de los identificadores de la aplicacion.
    private static final String ID_PREFIX =
            "com.saucelabs.mydemoapp.android:id/";

    // Selectores del catalogo.
    private final By catalogTitle = By.id(ID_PREFIX + "productTV");
    private final By cartButton = AppiumBy.accessibilityId("View cart");

    // Inicializa la pagina con el driver existente.
    public CatalogPage(AndroidDriver driver) {
        super(driver);
    }

    // Obtiene el titulo del catalogo.
    public String getCatalogTitle() {
        return getText(catalogTitle);
    }

    // Selecciona un producto por su nombre.
    public void selectProduct(String productName) {

        By productImage = By.xpath(
                "//*[@resource-id='" + ID_PREFIX + "titleTV'"
                        + " and @text='" + productName + "']"
                        + "/../*[@resource-id='" + ID_PREFIX + "productIV']"
        );

        click(productImage);
    }

    // Abre el carrito de compras.
    public void openCart() {
        click(cartButton);
    }
}