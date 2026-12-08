package com.avl.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

// Representa la pantalla de detalle del producto.
public class ProductPage extends BasePage {

    // Prefijo de los identificadores de la aplicacion.
    private static final String ID_PREFIX =
            "com.saucelabs.mydemoapp.android:id/";

    // Selectores del detalle del producto.
    private final By productTitle = By.id(ID_PREFIX + "productTV");
    private final By increaseButton = By.id(ID_PREFIX + "plusIV");
    private final By decreaseButton = By.id(ID_PREFIX + "minusIV");
    private final By quantity = By.id(ID_PREFIX + "noTV");
    private final By addToCartButton = By.id(ID_PREFIX + "cartBt");

    // Inicializa la pagina con el driver existente.
    public ProductPage(AndroidDriver driver) {
        super(driver);
    }

    // Obtiene el nombre del producto.
    public String getProductName() {
        return getText(productTitle);
    }

    // Aumenta la cantidad del producto.
    public void increaseQuantity() {
        click(increaseButton);
    }

    // Disminuye la cantidad del producto.
    public void decreaseQuantity() {
        click(decreaseButton);
    }

    // Obtiene la cantidad seleccionada.
    public int getQuantity() {
        return Integer.parseInt(getText(quantity).trim());
    }

    // Verifica que el boton de agregar al carrito sea visible.
    public boolean isAddToCartVisible() {
        return waitForVisibility(addToCartButton).isDisplayed();
    }

    // Agrega el producto al carrito.
    public void addToCart() {
        click(addToCartButton);
    }
}