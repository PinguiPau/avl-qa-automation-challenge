package com.avl.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.math.BigDecimal;

// Representa el carrito de compras.
public class CartPage extends BasePage {

    // Prefijo de los identificadores de la aplicacion.
    private static final String ID_PREFIX =
            "com.saucelabs.mydemoapp.android:id/";

    // Selectores del carrito.
    private final By cartTitle = By.id(ID_PREFIX + "productTV");
    private final By productName = By.id(ID_PREFIX + "titleTV");
    private final By productPrice = By.id(ID_PREFIX + "priceTV");
    private final By increaseButton = By.id(ID_PREFIX + "plusIV");
    private final By decreaseButton = By.id(ID_PREFIX + "minusIV");
    private final By quantity = By.id(ID_PREFIX + "noTV");
    private final By removeButton = By.id(ID_PREFIX + "removeBt");
    private final By totalItems = By.id(ID_PREFIX + "itemsTV");
    private final By totalPrice = By.id(ID_PREFIX + "totalPriceTV");

    // Inicializa la pagina con el driver existente.
    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    // Obtiene el titulo del carrito.
    public String getCartTitle() {
        return getText(cartTitle);
    }

    // Obtiene el nombre del producto.
    public String getProductName() {
        return getText(productName);
    }

    // Obtiene el precio unitario.
    public BigDecimal getProductPrice() {
        return parsePrice(getText(productPrice));
    }

    // Aumenta la cantidad del producto.
    public void increaseQuantity() {
        click(increaseButton);
    }

    // Disminuye la cantidad del producto.
    public void decreaseQuantity() {
        click(decreaseButton);
    }

    // Obtiene la cantidad del producto.
    public int getQuantity() {
        return Integer.parseInt(getText(quantity).trim());
    }

    // Obtiene el total de articulos.
    public int getTotalItems() {
        String text = getText(totalItems).trim();
        return Integer.parseInt(text.split("\\s+")[0]);
    }

    // Obtiene el precio total del carrito.
    public BigDecimal getTotalPrice() {
        return parsePrice(getText(totalPrice));
    }

    // Elimina el producto del carrito.
    public void removeProduct() {
        click(removeButton);
    }

    // Convierte el texto del precio en un valor decimal.
    private BigDecimal parsePrice(String price) {
        return new BigDecimal(
                price.replace("$", "").trim()
        );
    }
}
