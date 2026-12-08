
# Diseño y priorización de casos de prueba

## 1. Objetivo

Validar las funcionalidades principales de Sauce Labs My Demo App y los servicios REST de DummyJSON mediante escenarios positivos, negativos, de validación de datos y de tiempo de respuesta.

El diseño de los casos de prueba busca garantizar la cobertura de las funcionalidades requeridas, priorizando los escenarios según su impacto sobre el usuario, el negocio y la integración entre sistemas.

Los casos fueron diseñados antes de su implementación automatizada y posteriormente actualizados para mantener la trazabilidad con el código desarrollado.

---

## 2. Casos de prueba móvil

**Aplicación:** Sauce Labs My Demo App – Android.

**Versión de la aplicación:** 2.3.0 – Build 27.

**Entorno:** Android 14 – API Level 34.

**Herramientas de automatización:** Appium, UiAutomator2, Java y JUnit 5.

| ID | Título | Precondiciones | Pasos | Resultado esperado | Prioridad | ¿Automatizado? |
|---|---|---|---|---|---|---|
| MOB-001 | Inicio de sesión exitoso | Aplicación instalada. Usuario sin sesión iniciada. Credenciales válidas disponibles. | 1. Abrir el menú. 2. Seleccionar Log In. 3. Ingresar `bod@example.com`. 4. Ingresar `10203040`. 5. Presionar Login. 6. Verificar el catálogo. 7. Abrir nuevamente el menú. | Se muestra el catálogo de productos con el título `Products` y la opción Log Out en el menú, confirmando el estado de autenticación. | Alta | Sí |
| MOB-002 | Inicio de sesión con usuario bloqueado | Aplicación instalada. Usuario sin sesión iniciada. Usuario bloqueado disponible. | 1. Abrir el menú. 2. Seleccionar Log In. 3. Ingresar `alice@example.com`. 4. Ingresar `10203040`. 5. Presionar Login. 6. Verificar el mensaje de error. | Se impide el inicio de sesión y se muestra el mensaje `Sorry this user has been locked out.` | Alta | Sí |
| MOB-003 | Inicio de sesión con campos vacíos | Aplicación instalada. Usuario sin sesión iniciada. | 1. Abrir el menú. 2. Seleccionar Log In. 3. Dejar usuario y contraseña vacíos. 4. Presionar Login. 5. Verificar el mensaje de validación. | Se muestra el mensaje `Username is required` en el formulario de inicio de sesión. | Media | Sí |
| MOB-004 | Navegación del catálogo al detalle del producto | Aplicación instalada. Catálogo de productos disponible. Producto Sauce Labs Backpack disponible. | 1. Acceder al catálogo. 2. Localizar Sauce Labs Backpack. 3. Seleccionar el producto. 4. Verificar el nombre del producto. 5. Verificar la disponibilidad del botón Add to Cart. | Se muestra la pantalla de detalle con el nombre `Sauce Labs Backpack` y el botón Add to Cart visible. | Alta | Sí |
| MOB-005 | Agregar producto y modificar cantidad en el carrito | Aplicación instalada. Carrito vacío. Producto Sauce Labs Backpack disponible con precio unitario de $29.99. | 1. Seleccionar Sauce Labs Backpack. 2. Agregar una unidad al carrito. 3. Abrir el carrito. 4. Verificar título, nombre del producto y precio unitario. 5. Validar cantidad del producto, cantidad total de artículos y valor total. 6. Incrementar a dos unidades. 7. Validar cantidades y valor total. 8. Disminuir a una unidad. 9. Validar nuevamente las cantidades y el valor total. | Se muestra el título `My Cart`, el producto correcto y su precio unitario de $29.99. La cantidad del producto y la cantidad total de artículos cambian de 1 a 2 y nuevamente a 1. El valor total cambia de $29.99 a $59.98 y regresa a $29.99. | Alta | Sí |

### Justificación de selección y prioridades

Se asignó prioridad alta a la autenticación, debido a que un fallo podría impedir el acceso de usuarios válidos o permitir el acceso de usuarios bloqueados.

La navegación y la gestión del carrito son funcionalidades esenciales del proceso de compra, cuyos errores podrían generar abandono de compras o inconsistencias en los precios.

La validación de campos vacíos tiene prioridad media porque mejora la experiencia del usuario y evita el envío de información incompleta.

---

## 3. Casos de prueba API REST

**API:** DummyJSON.

**URL base:** `https://dummyjson.com`

**Herramientas de automatización:** Playwright Test, JavaScript y AJV.

| ID | Título | Precondiciones | Pasos | Resultado esperado | Prioridad | ¿Automatizado? |
|---|---|---|---|---|---|---|
| API-001 | Consultar un producto existente | API disponible. Producto con ID 1 existente. URL base configurada. | 1. Obtener el identificador desde los datos de prueba. 2. Configurar GET `/products/1`. 3. Enviar la solicitud. 4. Validar código de estado. 5. Validar Content-Type. 6. Verificar ID retornado. | HTTP 200. El encabezado Content-Type contiene `application/json`. El producto retornado tiene ID 1. | Alta | Sí |
| API-002 | Crear un producto con datos dinámicos | API disponible. Datos de prueba configurados. | 1. Obtener el título base y el precio desde los datos de prueba. 2. Generar un título dinámico mediante una marca de tiempo. 3. Configurar POST `/products/add`. 4. Construir el cuerpo JSON con el título generado y el precio. 5. Enviar la solicitud. 6. Validar código de estado, identificador y datos retornados. | HTTP 201. La respuesta contiene un identificador numérico mayor que cero. El título y el precio retornados coinciden con los datos enviados. | Alta | Sí |
| API-003 | Consultar un producto inexistente | API disponible. Identificador de producto inexistente configurado. | 1. Obtener el identificador inexistente desde los datos de prueba. 2. Configurar GET `/products/999999`. 3. Enviar la solicitud. 4. Validar código de estado. 5. Verificar el mensaje de error. | HTTP 404. La respuesta contiene el mensaje `Product with id '999999' not found`. | Alta | Sí |
| API-004 | Validar estructura JSON mediante JSON Schema | API disponible. Producto existente. JSON Schema definido. AJV instalado. | 1. Enviar GET `/products/1`. 2. Validar código de estado. 3. Obtener el cuerpo de respuesta. 4. Compilar el esquema mediante AJV. 5. Validar los campos obligatorios y sus tipos de datos. | HTTP 200. La respuesta cumple con el esquema definido: `id` de tipo integer, `title` de tipo string, `description` de tipo string, `price` de tipo number, `category` de tipo string y `stock` de tipo integer. | Alta | Sí |
| API-005 | Validar tiempo de respuesta | API disponible. Conexión a internet activa. Variable MAX_RESPONSE_TIME configurada en 1500 milisegundos. | 1. Obtener y validar el límite de tiempo configurado. 2. Registrar el tiempo inicial mediante performance.now(). 3. Enviar GET `/products/1`. 4. Registrar el tiempo al finalizar la petición. 5. Calcular el tiempo transcurrido. 6. Validar código de estado. 7. Comparar el tiempo obtenido con el límite establecido. | HTTP 200. El tiempo de respuesta observado es estrictamente inferior a 1500 milisegundos. | Media | Sí |

### Justificación de selección y prioridades

Las operaciones de consulta y creación de productos tienen prioridad alta porque son fundamentales para garantizar la disponibilidad y el procesamiento correcto de la información.

La validación de errores y del esquema JSON permite detectar inconsistencias que podrían afectar la integración con otros sistemas.

El tiempo de respuesta tiene prioridad media porque una respuesta lenta afecta la experiencia del usuario, aunque la funcionalidad pueda completarse correctamente.

---

## 4. Matriz de trazabilidad

La siguiente matriz establece la relación entre los casos de prueba diseñados y los archivos responsables de su automatización.

### 4.1. Automatización móvil

| ID | Funcionalidad | Clase de prueba |
|---|---|---|
| MOB-001 | Autenticación exitosa | LoginTest.java |
| MOB-002 | Autenticación con usuario bloqueado | LoginTest.java |
| MOB-003 | Validación de campos obligatorios | LoginTest.java |
| MOB-004 | Navegación y detalle de producto | CatalogTest.java |
| MOB-005 | Gestión del carrito de compras | CartTest.java |

Ubicación de las clases:

```text id="w92qne"
src/test/java/com/avl/qa/tests/
```

### 4.2. Automatización API REST

| ID | Funcionalidad | Archivo de prueba |
|---|---|---|
| API-001 | Consulta exitosa | products.spec.js |
| API-002 | Creación de producto | products.spec.js |
| API-003 | Consulta de recurso inexistente | products.spec.js |
| API-004 | Validación de JSON Schema | products.spec.js |
| API-005 | Validación del tiempo de respuesta | products.spec.js |

Ubicación del archivo:

```text id="0hj8cu"
api/tests/products.spec.js
```

Los identificadores permiten relacionar los escenarios documentados con su implementación y facilitar la identificación de los resultados durante las ejecuciones.

---

## 5. Cobertura de automatización

| Módulo | Casos diseñados | Casos automatizados | Cobertura |
|---|---:|---:|---:|
| Automatización móvil | 5 | 5 | 100% |
| Automatización API REST | 5 | 5 | 100% |
| **Total** | **10** | **10** | **100%** |

La cobertura de automatización se calcula mediante:

```text id="i1ty7r"
Cobertura = (Casos automatizados / Casos diseñados) x 100

Cobertura = (10 / 10) x 100

Cobertura = 100%
```

Este porcentaje corresponde exclusivamente a los diez casos de prueba diseñados para el alcance del proyecto.

No representa la cobertura total de funcionalidades de las aplicaciones bajo prueba ni la cobertura del código fuente de dichas aplicaciones.

El estado automatizado indica que el escenario cuenta con una implementación en código. Los resultados de aprobación o fallo se consultan en los reportes correspondientes a cada ejecución.

---

## 6. Verificaciones técnicas complementarias

Además de los diez casos principales, se implementaron pruebas auxiliares para verificar componentes técnicos del framework de automatización móvil.

| Clase | Propósito |
|---|---|
| ConnectionTest.java | Verificar la creación de una sesión de Appium y la conexión con la aplicación Android. |
| TestDataReaderTest.java | Verificar el funcionamiento de la clase encargada de cargar los datos de prueba externos. |

Estas verificaciones no se incluyen en el cálculo de cobertura de los diez casos principales, debido a que su objetivo es validar componentes de soporte del framework.

---

## 7. Gestión de datos de prueba

### 7.1. Datos de automatización móvil

Los datos de entrada y resultados esperados se encuentran centralizados en:

```text id="8vhctg"
src/test/resources/testdata/mobile-test-data.properties
```

El archivo contiene:

- Credenciales de usuarios de demostración.
- Mensajes de error esperados.
- Nombre del producto.
- Precio unitario esperado.
- Cantidad inicial del carrito.
- Cantidad modificada del carrito.

### 7.2. Datos de automatización API

Los datos utilizados se encuentran en:

```text id="c4w5jf"
api/testdata/products.data.json
```

El archivo contiene:

- Identificador de producto existente.
- Identificador de producto inexistente.
- Título base del producto.
- Precio del producto.

La prueba API-002 genera dinámicamente el título mediante una marca de tiempo, mientras que el precio se obtiene del archivo de datos.

### 7.3. Esquema de validación

La estructura esperada de los productos se encuentra definida en:

```text id="k80b9r"
api/schemas/product.schema.json
```

El esquema utiliza JSON Schema Draft-07 y establece seis propiedades obligatorias con sus respectivos tipos de datos.

Se permite la presencia de propiedades adicionales, debido a que el objetivo es validar los campos esenciales definidos para el escenario.

---

## 8. Independencia de los casos de prueba

Los escenarios automatizados fueron diseñados para ejecutarse de manera independiente, evitando establecer dependencias directas entre los resultados de diferentes pruebas.

### Automatización móvil

- Se crea una nueva sesión de Appium antes de cada prueba.
- Se finaliza la sesión al terminar cada escenario.
- Se utiliza la configuración noReset=false.
- Cada escenario realiza las acciones necesarias para alcanzar su estado inicial.
- Los datos se obtienen desde un archivo externo.

### Automatización API

- Cada escenario realiza sus propias solicitudes HTTP.
- Las consultas utilizan productos existentes previamente.
- El escenario negativo utiliza un identificador inexistente.
- La prueba de creación genera un título dinámico.
- Ninguna prueba depende del identificador generado por otra prueba.

---

## 9. Observaciones de pruebas exploratorias

### 9.1. Comportamiento de la autenticación móvil

Durante la exploración manual se observó que la aplicación móvil permite iniciar sesión con algunas credenciales arbitrarias.

Por esta razón, se seleccionó el usuario bloqueado `alice@example.com` como escenario negativo reproducible.

No se asume que la aplicación de demostración implemente un sistema de autenticación equivalente al de un ambiente productivo.

### 9.2. Validación del inicio de sesión exitoso

El catálogo de productos también puede visualizarse sin autenticación.

Por esta razón, el escenario MOB-001 verifica adicionalmente la presencia de la opción Log Out en el menú, evitando considerar la visualización del catálogo como evidencia suficiente de autenticación exitosa.

### 9.3. Validación de campos obligatorios

Al enviar el formulario de inicio de sesión con ambos campos vacíos, la aplicación muestra el mensaje `Username is required`.

El escenario MOB-003 valida este comportamiento observado durante la exploración.

### 9.4. Persistencia de productos en DummyJSON

DummyJSON simula la creación de productos sin persistirlos permanentemente.

Por esta razón, API-002 valida el código de estado, el identificador generado y los datos retornados, sin realizar una consulta posterior que dependa de la persistencia del recurso.

### 9.5. Tiempo de respuesta

La prueba API-005 realiza una medición individual del tiempo transcurrido durante una solicitud HTTP.

El resultado puede variar según la conexión a internet, la latencia de red y la disponibilidad del servicio externo.

Esta validación no corresponde a una prueba de carga, estrés o concurrencia.

---

## 10. Evidencias y resultados

Los resultados de ejecución se generan mediante los siguientes mecanismos:

| Módulo | Herramienta de reporte | Ubicación |
|---|---|---|
| Automatización móvil | Maven Surefire Report | target/reports/surefire.html |
| Automatización API | Playwright HTML Reporter | api/reports/html/index.html |

Los resultados originales y archivos complementarios se encuentran en:

```text id="ngj36r"
target/surefire-reports/
api/reports/test-results/
```

También se configuró la generación y almacenamiento de reportes como artifacts mediante GitHub Actions.

Las instrucciones detalladas para ejecutar las pruebas y consultar los reportes se encuentran en:

[README.md](README.md)

Los resultados deben interpretarse de acuerdo con la ejecución correspondiente, ya que pueden variar según las condiciones del entorno y la disponibilidad de los servicios utilizados.
