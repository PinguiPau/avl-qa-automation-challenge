import { test, expect } from '@playwright/test';
import testData from '../testdata/products.data.json';
import Ajv from 'ajv';
import productSchema from '../schemas/product.schema.json';

// Agrupa las pruebas del recurso productos.
test.describe('Products API', () => {

    // Valida la consulta exitosa de un producto.
    test('API-001 - Consulta exitosa de un producto', async ({ request }) => {

        // Obtiene los datos de prueba.
        const productId = testData.existingProductId;

        // Ejecuta la peticion GET.
        const response = await request.get(`/products/${productId}`);

        // Valida el codigo de estado.
        expect(response.status()).toBe(200);

        // Valida el encabezado de respuesta.
        expect(response.headers()['content-type']).toContain('application/json');

        // Obtiene el cuerpo de la respuesta.
        const body = await response.json();

        // Valida el identificador del producto.
        expect(body.id).toBe(productId);

    });

    // Valida la creacion exitosa de un producto.
    test('API-002 - Creacion exitosa de un producto', async ({ request }) => {

        // Genera los datos dinamicos del producto.
        const newProduct = {
            title: `${testData.newProduct.title}-${Date.now()}`,
            price: testData.newProduct.price
        };

        // Ejecuta la peticion POST.
        const response = await request.post('/products/add', {
            data: newProduct
        });

        // Valida el codigo de estado.
        expect(response.status()).toBe(201);

        // Obtiene el cuerpo de la respuesta.
        const body = await response.json();

        // Valida el identificador generado.
        expect(body.id).toEqual(expect.any(Number));
        expect(body.id).toBeGreaterThan(0);

        // Valida los datos del producto creado.
        expect(body.title).toBe(newProduct.title);
        expect(body.price).toBe(newProduct.price);

    });

    // Valida la consulta de un producto inexistente.
    test('API-003 - Consulta de un producto inexistente', async ({ request }) => {

        // Obtiene el identificador inexistente.
        const productId = testData.nonExistingProductId;

        // Ejecuta la peticion GET.
        const response = await request.get(`/products/${productId}`);

        // Valida el codigo de estado.
        expect(response.status()).toBe(404);

        // Obtiene el cuerpo de la respuesta.
        const body = await response.json();

        // Valida el mensaje de error.
        expect(body.message).toBe(`Product with id '${productId}' not found`);

    });

    // Valida el contrato de respuesta del producto.
    test('API-004 - Validacion de JSON Schema', async ({ request }) => {

        // Obtiene los datos de prueba.
        const productId = testData.existingProductId;

        // Ejecuta la peticion GET.
        const response = await request.get(`/products/${productId}`);

        // Valida el codigo de estado.
        expect(response.status()).toBe(200);

        // Obtiene el cuerpo de la respuesta.
        const body = await response.json();

        // Inicializa el validador JSON Schema.
        const ajv = new Ajv({ allErrors: true });

        // Compila el esquema de validacion.
        const validate = ajv.compile(productSchema);

        // Valida la respuesta contra el esquema.
        const isValid = validate(body);

        // Verifica el cumplimiento del contrato.
        expect(
            isValid,
            JSON.stringify(validate.errors, null, 2)
        ).toBe(true);

    });

    // Valida el tiempo de respuesta de la API.
    test('API-005 - Validacion del tiempo de respuesta', async ({ request }) => {

        // Obtiene los datos y el tiempo maximo permitido.
        const productId = testData.existingProductId;
        const maxResponseTime = Number(process.env.MAX_RESPONSE_TIME);

        // Valida la configuracion del tiempo maximo.
        expect(Number.isFinite(maxResponseTime)).toBe(true);
        expect(maxResponseTime).toBeGreaterThan(0);

        // Registra el tiempo inicial.
        const startTime = performance.now();

        // Ejecuta la peticion GET.
        const response = await request.get(`/products/${productId}`);

        // Calcula el tiempo de respuesta.
        const responseTime = performance.now() - startTime;

        // Muestra el tiempo obtenido.
        console.log(`Tiempo de respuesta: ${responseTime.toFixed(2)} ms`);

        // Valida el codigo de estado.
        expect(response.status()).toBe(200);

        // Valida el tiempo de respuesta.
        expect(
            responseTime,
            `La respuesta debe tardar menos de ${maxResponseTime} ms`
        ).toBeLessThan(maxResponseTime);

    });

});