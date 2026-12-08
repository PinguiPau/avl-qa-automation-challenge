package com.avl.qa.tests;

import com.avl.qa.base.BaseTest;
import com.avl.qa.pages.CatalogPage;
import com.avl.qa.pages.ProductPage;
import com.avl.qa.pages.CartPage;
import com.avl.qa.utils.TestDataReader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Pruebas funcionales del carrito de compras.
public class CartTest extends BaseTest {

    private CatalogPage catalogPage;
    private ProductPage productPage;
    private CartPage cartPage;

    // Inicializa las paginas necesarias.
    @BeforeEach
    public void prepareCart() {
        catalogPage = new CatalogPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    // Valida la modificacion de cantidades y precios.
    @Test
    @DisplayName("MOB-005 - Modificacion de cantidades en el carrito")
    public void updateCartQuantity() {

        // Obtiene los datos de prueba.
        String expectedProduct = TestDataReader.get("product.name");

        BigDecimal expectedPrice = new BigDecimal(
                TestDataReader.get("product.price")
        );

        int initialQuantity = Integer.parseInt(
                TestDataReader.get("cart.initial.quantity")
        );

        int updatedQuantity = Integer.parseInt(
                TestDataReader.get("cart.updated.quantity")
        );

        // Selecciona y agrega el producto.
        catalogPage.selectProduct(expectedProduct);
        productPage.addToCart();
        catalogPage.openCart();

        // Valida la informacion del producto.
        assertEquals(
                "My Cart",
                cartPage.getCartTitle(),
                "El carrito debe estar visible"
        );

        assertEquals(
                expectedProduct,
                cartPage.getProductName(),
                "El nombre del producto no coincide"
        );

        assertEquals(
                0,
                expectedPrice.compareTo(cartPage.getProductPrice()),
                "El precio unitario no coincide"
        );

        // Valida el estado inicial.
        validateCart(initialQuantity, expectedPrice);

        // Aumenta y valida la cantidad.
        cartPage.increaseQuantity();
        validateCart(updatedQuantity, expectedPrice);

        // Disminuye y valida la cantidad.
        cartPage.decreaseQuantity();
        validateCart(initialQuantity, expectedPrice);
    }

    // Valida las cantidades y el precio total.
    private void validateCart(int expectedQuantity, BigDecimal unitPrice) {

        BigDecimal expectedTotal = unitPrice.multiply(
                BigDecimal.valueOf(expectedQuantity)
        );

        assertEquals(
                expectedQuantity,
                cartPage.getQuantity(),
                "La cantidad del producto no coincide"
        );

        assertEquals(
                expectedQuantity,
                cartPage.getTotalItems(),
                "El total de articulos no coincide"
        );

        assertEquals(
                0,
                expectedTotal.compareTo(cartPage.getTotalPrice()),
                "El precio total del carrito no coincide"
        );
    }
}