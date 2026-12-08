package com.avl.qa.tests;

import com.avl.qa.base.BaseTest;
import com.avl.qa.pages.CatalogPage;
import com.avl.qa.pages.ProductPage;
import com.avl.qa.utils.TestDataReader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Pruebas funcionales del catalogo.
public class CatalogTest extends BaseTest {

    private CatalogPage catalogPage;
    private ProductPage productPage;

    // Inicializa las paginas necesarias.
    @BeforeEach
    public void prepareCatalog() {
        catalogPage = new CatalogPage(driver);
        productPage = new ProductPage(driver);
    }

    // Valida la navegacion al detalle del producto.
    @Test
    @DisplayName("MOB-004 - Navegacion al detalle del producto")
    public void navigateToProductDetail() {

        String expectedProduct = TestDataReader.get("product.name");

        assertEquals(
                "Products",
                catalogPage.getCatalogTitle(),
                "El catalogo debe estar disponible"
        );

        catalogPage.selectProduct(expectedProduct);

        assertEquals(
                expectedProduct,
                productPage.getProductName(),
                "El nombre del producto seleccionado no coincide"
        );

        assertTrue(
                productPage.isAddToCartVisible(),
                "El boton Add to Cart debe estar visible"
        );
    }
}