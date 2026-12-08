# AVL QA Automation Challenge

[![API Automation Tests](https://github.com/PinguiPau/avl-qa-automation-challenge/actions/workflows/api-tests.yml/badge.svg?branch=main)](https://github.com/PinguiPau/avl-qa-automation-challenge/actions/workflows/api-tests.yml)
[![Mobile Automation Tests](https://github.com/PinguiPau/avl-qa-automation-challenge/actions/workflows/mobile-tests.yml/badge.svg?branch=main)](https://github.com/PinguiPau/avl-qa-automation-challenge/actions/workflows/mobile-tests.yml)

**Repositorio:** https://github.com/PinguiPau/avl-qa-automation-challenge

## 1. Descripción del proyecto

Este proyecto fue desarrollado como parte de la prueba técnica para el cargo de Ingeniero QA Automatización Junior de AVL Mobility Solutions.

Su objetivo es implementar una solución de automatización de pruebas móviles y pruebas de servicios API REST, aplicando buenas prácticas de desarrollo, mantenibilidad, reutilización de código, gestión de datos de prueba e integración continua.

La solución se divide en dos módulos independientes:

- **Automatización móvil:** validación de funcionalidades de la aplicación Android Sauce Labs My Demo App mediante Appium, Java y JUnit 5.
- **Automatización API REST:** validación de servicios de la API pública DummyJSON mediante Playwright y JavaScript.

El proyecto contempla diez casos de prueba principales y tres verificaciones técnicas auxiliares, generación de reportes HTML y configuración de pipelines de integración continua mediante GitHub Actions.

---

## 2. Alcance de las pruebas

### 2.1. Automatización móvil

Se validan las siguientes funcionalidades:

- Inicio de sesión exitoso.
- Inicio de sesión con un usuario bloqueado.
- Validación de campos obligatorios.
- Navegación desde el catálogo hasta el detalle de un producto.
- Adición de productos al carrito de compras.
- Incremento y disminución de cantidades.
- Validación de precios unitarios, cantidades y valores totales.

### 2.2. Automatización API REST

Se validan los siguientes aspectos:

- Consultas exitosas mediante el método GET.
- Creación de recursos mediante el método POST.
- Validación de códigos de estado HTTP.
- Validación de encabezados de respuesta.
- Generación dinámica de datos.
- Escenarios negativos.
- Validación de estructuras mediante JSON Schema.
- Validación de tiempos de respuesta inferiores a 1500 milisegundos.

---

## 3. Tecnologías utilizadas

### 3.1. Automatización móvil

| Tecnología | Versión utilizada | Propósito |
|---|---|---|
| Java JDK | 21.0.2 | Lenguaje de programación |
| Apache Maven | 3.9.14 | Gestión de dependencias y ejecución |
| Appium Server | 3.9.1 | Servidor de automatización móvil |
| Appium Java Client | 9.4.0 | Comunicación entre Java y Appium |
| UiAutomator2 | 8.7.3 | Motor de automatización Android |
| Selenium WebDriver | 4.28.1 | Interacción con elementos y esperas explícitas |
| JUnit Jupiter | 5.11.4 | Framework de pruebas |
| Maven Surefire | 3.5.2 | Ejecución de pruebas |
| Maven Surefire Report | 3.5.2 | Generación de reportes HTML |
| Android | 14 - API 34 | Sistema operativo del emulador |
| Sauce Labs My Demo App | 2.3.0 - Build 27 | Aplicación bajo prueba |

### 3.2. Automatización API

| Tecnología | Versión utilizada | Propósito |
|---|---|---|
| JavaScript | ECMAScript moderno | Lenguaje de programación |
| Node.js | 24.14.0 | Entorno de ejecución |
| npm | 11.9.0 | Gestión de dependencias |
| Playwright Test | 1.65.2 | Automatización de pruebas API |
| AJV | 8.20.0 | Validación de JSON Schema |
| DummyJSON | API pública | Servicio REST bajo prueba |

### 3.3. Herramientas complementarias

| Herramienta | Propósito |
|---|---|
| Android Studio | Administración del SDK y emulador Android |
| Appium Inspector | Inspección de elementos móviles |
| ADB | Comunicación con dispositivos Android |
| Git | Control de versiones |
| GitHub | Alojamiento del código fuente |
| GitHub Actions | Integración continua |
| IntelliJ IDEA | Entorno de desarrollo |

---

## 4. Arquitectura del proyecto

### 4.1. Automatización móvil

La automatización móvil utiliza el patrón de diseño **Page Object Model (POM)**, cuyo propósito es separar la lógica de interacción con la aplicación de la lógica de validación de las pruebas.

Cada pantalla de la aplicación cuenta con una clase que encapsula sus localizadores y acciones.

La arquitectura se divide en las siguientes capas:

| Capa | Responsabilidad |
|---|---|
| config | Configuración y creación del driver de Appium |
| base | Inicialización y finalización de las sesiones de prueba |
| pages | Localizadores y acciones de las pantallas |
| tests | Escenarios de prueba y validaciones |
| utils | Funcionalidades reutilizables |
| testdata | Datos de entrada y resultados esperados |

Flujo de ejecución:

```text
JUnit Test
    |
    v
BaseTest
    |
    v
DriverFactory
    |
    v
Page Objects
    |
    v
BasePage
    |
    v
Appium Server
    |
    v
UiAutomator2
    |
    v
Aplicacion Android
```

### Buenas prácticas implementadas

- Separación de responsabilidades.
- Reutilización de métodos mediante clases base.
- Uso de esperas explícitas.
- Captura de evidencias de diagnóstico ante fallos de interacción móvil.
- Priorización de localizadores accessibility ID y resource ID.
- Uso puntual de XPath relativo para identificar productos dinámicamente.
- Separación de datos de prueba.
- Independencia entre escenarios.
- Inicialización y cierre del driver por cada prueba.
- Uso de aserciones para verificar resultados.
- Uso de BigDecimal para validar operaciones monetarias sin errores de precisión asociados a números de punto flotante.

### 4.2. Automatización API REST

La automatización API utiliza Playwright Test para realizar peticiones HTTP sin necesidad de iniciar un navegador.

La estructura separa los escenarios de prueba, datos de entrada, esquemas JSON y configuración del entorno.

| Componente | Responsabilidad |
|---|---|
| tests | Escenarios de prueba y aserciones |
| schemas | Definición de estructuras JSON esperadas |
| testdata | Datos utilizados durante las pruebas |
| playwright.config.js | Configuración general de ejecución |
| .env | Variables de entorno locales |
| .env.example | Plantilla de configuración |
| reports | Resultados y reportes generados |

Flujo de ejecución:

```text
Playwright Test
    |
    v
Configuracion y datos de prueba
    |
    v
HTTP Request
    |
    v
DummyJSON API
    |
    v
HTTP Response
    |
    v
Validaciones y JSON Schema
    |
    v
Reporte HTML
```

---

## 5. Estructura del proyecto

```text
avl-qa-automation-challenge/
|
|-- .github/
|   |-- workflows/
|       |-- api-tests.yml
|       |-- mobile-tests.yml
|
|-- api/
|   |-- schemas/
|   |   |-- product.schema.json
|   |
|   |-- testdata/
|   |   |-- products.data.json
|   |
|   |-- tests/
|   |   |-- products.spec.js
|   |
|   |-- .env.example
|   |-- package.json
|   |-- package-lock.json
|   |-- playwright.config.js
|
|-- src/
|   |-- test/
|       |-- java/
|       |   |-- com/avl/qa/
|       |       |-- base/
|       |       |   |-- BaseTest.java
|       |       |
|       |       |-- config/
|       |       |   |-- DriverFactory.java
|       |       |
|       |       |-- pages/
|       |       |   |-- BasePage.java
|       |       |   |-- MenuPage.java
|       |       |   |-- LoginPage.java
|       |       |   |-- CatalogPage.java
|       |       |   |-- ProductPage.java
|       |       |   |-- CartPage.java
|       |       |
|       |       |-- tests/
|       |       |   |-- ConnectionTest.java
|       |       |   |-- TestDataReaderTest.java
|       |       |   |-- LoginTest.java
|       |       |   |-- CatalogTest.java
|       |       |   |-- CartTest.java
|       |       |
|       |       |-- utils/
|       |           |-- TestDataReader.java
|       |
|       |-- resources/
|           |-- testdata/
|               |-- mobile-test-data.properties
|
|-- .gitignore
|-- pom.xml
|-- README.md
|-- TEST_CASES.md
|-- AI_USAGE.md
|-- SECURITY_NOTES.md
|-- TROUBLESHOOTING.md
```

Las carpetas de dependencias, reportes, archivos temporales y configuraciones locales no se incluyen en el repositorio, debido a que se generan durante la instalación o ejecución del proyecto.

---

## 6. Requisitos previos e instalación

Las siguientes instrucciones están orientadas a un entorno Windows 10 o Windows 11.

Se recomienda utilizar las versiones indicadas en la sección de tecnologías para reducir posibles incompatibilidades.

Los módulos móvil y API son independientes. No es necesario instalar Android Studio, Java o Appium si únicamente se desea ejecutar la automatización API.

### 6.1. Instalar Git

Git permite descargar el repositorio y gestionar el control de versiones.

1. Ingresar al sitio oficial:

   https://git-scm.com/downloads

2. Descargar el instalador correspondiente a Windows.
3. Ejecutar el instalador.
4. Mantener habilitada la opción que permite utilizar Git desde la terminal.
5. Finalizar la instalación.
6. Abrir una nueva terminal y ejecutar:

```bash
git --version
```

Si la instalación fue exitosa, se mostrará la versión instalada de Git.

### 6.2. Instalar Java JDK 21

Java es necesario para compilar y ejecutar las pruebas móviles.

1. Ingresar al sitio oficial de Eclipse Adoptium:

   https://adoptium.net/temurin/releases/

2. Seleccionar Java 21 LTS.
3. Seleccionar Windows como sistema operativo.
4. Seleccionar la arquitectura correspondiente al equipo.
5. Descargar e instalar el paquete JDK.
6. Identificar la ruta donde quedó instalado Java.

Ejemplo:

```text
C:\Program Files\Java\jdk-21.0.2
```

La ruta puede variar dependiendo de la distribución seleccionada.

#### Configurar JAVA_HOME

1. Abrir el menú de inicio de Windows.
2. Buscar "Editar las variables de entorno del sistema".
3. Seleccionar "Variables de entorno".
4. Crear una nueva variable llamada:

```text
JAVA_HOME
```

5. Asignar como valor la ruta de instalación del JDK.
6. Editar la variable Path.
7. Agregar la siguiente entrada:

```text
%JAVA_HOME%\bin
```

8. Guardar los cambios.
9. Cerrar y abrir nuevamente la terminal.

Verificar la instalación:

```bash
java -version
javac -version
```

Ambos comandos deben mostrar una versión correspondiente a Java 21.

### 6.3. Instalar Apache Maven

Maven permite administrar las dependencias Java y ejecutar las pruebas automatizadas.

1. Ingresar al sitio oficial:

   https://maven.apache.org/download.cgi

2. Descargar la distribución binaria ZIP de Apache Maven.
3. Descomprimir el archivo en una carpeta de fácil acceso.

Ejemplo:

```text
C:\Tools\apache-maven-3.9.14
```

4. Abrir las variables de entorno de Windows.
5. Crear la variable MAVEN_HOME con la ruta de Maven.
6. Agregar al Path la siguiente entrada:

```text
%MAVEN_HOME%\bin
```

7. Guardar los cambios y abrir una nueva terminal.

Verificar:

```bash
mvn -version
```

El resultado debe mostrar la versión de Maven y la versión de Java utilizada.

No es necesario descargar manualmente las dependencias de Appium Java Client, Selenium o JUnit, debido a que se encuentran declaradas en el archivo pom.xml.

### 6.4. Instalar Node.js y npm

Node.js es necesario para ejecutar Appium Server y las pruebas API con Playwright.

1. Ingresar al sitio oficial:

   https://nodejs.org/en/download

2. Descargar Node.js 24 LTS.
3. Ejecutar el instalador.
4. Mantener habilitada la instalación de npm y la configuración del Path.
5. Finalizar la instalación.
6. Abrir una nueva terminal.

Verificar:

```bash
node -v
npm -v
```

### 6.5. Instalar Android Studio

Android Studio permite instalar las herramientas necesarias para crear y ejecutar un dispositivo Android virtual.

1. Ingresar al sitio oficial:

   https://developer.android.com/studio

2. Descargar Android Studio.
3. Ejecutar el instalador.
4. Mantener habilitada la instalación del Android SDK y Android Virtual Device.
5. Finalizar la instalación.
6. Abrir Android Studio.

#### Configurar el Android SDK

Desde la pantalla inicial de Android Studio:

1. Seleccionar More Actions.
2. Seleccionar SDK Manager.
3. En la pestaña SDK Platforms, instalar Android 14 (API Level 34).
4. En la pestaña SDK Tools, verificar la instalación de:

   - Android SDK Platform-Tools.
   - Android SDK Build-Tools.
   - Android Emulator.
   - Android SDK Command-line Tools (latest).

5. Seleccionar Apply.
6. Aceptar las licencias correspondientes.
7. Esperar a que finalice la instalación.

#### Configurar ANDROID_HOME

Identificar la ruta del Android SDK desde SDK Manager.

La ubicación predeterminada en Windows suele ser:

```text
C:\Users\<usuario>\AppData\Local\Android\Sdk
```

Crear una variable de entorno llamada:

```text
ANDROID_HOME
```

Asignar como valor la ruta real del Android SDK.

Agregar las siguientes entradas a la variable Path:

```text
%ANDROID_HOME%\platform-tools
%ANDROID_HOME%\emulator
%ANDROID_HOME%\cmdline-tools\latest\bin
```

Si Windows no reconoce los comandos después de configurar estas variables, agregar directamente las rutas absolutas correspondientes a las carpetas del SDK.

Guardar los cambios y abrir una nueva terminal.

Verificar:

```bash
adb version
emulator -version
sdkmanager --version
```

### 6.6. Crear un emulador Android

1. Abrir Android Studio.
2. Seleccionar Device Manager o Virtual Device Manager.
3. Seleccionar Create Virtual Device.
4. Elegir un dispositivo de tipo Phone.

Se recomienda utilizar un perfil Pixel compatible.

5. Seleccionar una imagen de sistema con las siguientes características:

   - Android 14.
   - API Level 34.
   - Arquitectura x86_64 para equipos compatibles.
   - Google APIs.

6. Descargar la imagen si todavía no está instalada.
7. Finalizar la creación del dispositivo.
8. Presionar el botón de ejecución del emulador.
9. Esperar hasta que Android termine de iniciar.

Verificar desde la terminal:

```bash
adb devices
```

Resultado esperado:

```text
List of devices attached
emulator-5554    device
```

El identificador del emulador puede variar.

Verificar el nivel de API:

```bash
adb shell getprop ro.build.version.sdk
```

Resultado esperado:

```text
34
```

Se recomienda mantener únicamente un dispositivo Android conectado durante la ejecución de las pruebas.

La configuración local utiliza Google APIs. En GitHub Actions se utiliza una imagen AOSP (`default`) como medida de mitigación de un incidente del entorno; no es necesario modificar el emulador local si funciona correctamente.

### 6.7. Instalar Appium Server

Appium permite automatizar la interacción con aplicaciones móviles.

Ejecutar desde la terminal:

```bash
npm install -g appium@3.9.1
```

Verificar:

```bash
appium --version
```

Versión utilizada en el proyecto:

```text
3.9.1
```

### 6.8. Instalar el driver UiAutomator2

UiAutomator2 permite que Appium interactúe con aplicaciones Android.

Ejecutar:

```bash
appium driver install uiautomator2@8.7.3
```

Verificar:

```bash
appium driver list --installed
```

Resultado esperado:

```text
uiautomator2@8.7.3 [installed (npm)]
```

Opcionalmente, ejecutar el diagnóstico del entorno:

```bash
appium driver doctor uiautomator2
```

Este comando permite identificar posibles problemas relacionados con la configuración de Android, Java y las herramientas requeridas por el driver.

### 6.9. Instalar Sauce Labs My Demo App

La aplicación utilizada para las pruebas móviles es Sauce Labs My Demo App para Android.

Repositorio oficial:

https://github.com/saucelabs/my-demo-app-android

Versiones disponibles:

https://github.com/saucelabs/my-demo-app-android/releases

Versión utilizada:

```text
Version: 2.3.0
Build: 27
Archivo: mda-2.3.0-27.apk
```

Pasos de instalación:

1. Ingresar a la sección Releases del repositorio oficial.
2. Buscar la versión 2.3.0.
3. Descargar el archivo mda-2.3.0-27.apk.
4. Iniciar el emulador Android.
5. Abrir una terminal en la carpeta donde se descargó el APK.
6. Ejecutar:

```bash
adb install -r mda-2.3.0-27.apk
```

Resultado esperado:

```text
Performing Streamed Install
Success
```

También es posible instalar la aplicación arrastrando el archivo APK directamente sobre la ventana del emulador.

Verificar el paquete instalado:

```bash
adb shell pm list packages com.saucelabs.mydemoapp.android
```

Resultado esperado:

```text
package:com.saucelabs.mydemoapp.android
```

Verificar la versión desde CMD:

```cmd
adb shell dumpsys package com.saucelabs.mydemoapp.android | findstr "versionName versionCode"
```

Desde PowerShell:

```powershell
adb shell dumpsys package com.saucelabs.mydemoapp.android | Select-String "versionName|versionCode"
```

Resultado esperado:

```text
versionCode=27 minSdk=21 targetSdk=31
versionName=2.3.0
```

### 6.10. Instalar Appium Inspector (opcional)

Appium Inspector permite visualizar la jerarquía de elementos de una aplicación móvil e identificar sus localizadores.

No es obligatorio para ejecutar las pruebas automatizadas.

Descarga oficial:

https://github.com/appium/appium-inspector/releases

Para establecer una sesión de inspección:

1. Iniciar el emulador.
2. Iniciar Appium Server.
3. Abrir Appium Inspector.
4. Configurar los siguientes valores:

```text
Remote Host: 127.0.0.1
Remote Port: 4723
Remote Path: /
```

5. Configurar las capacidades:

```json
{
  "platformName": "Android",
  "appium:deviceName": "Android Emulator",
  "appium:automationName": "UiAutomator2",
  "appium:appPackage": "com.saucelabs.mydemoapp.android",
  "appium:appActivity": "com.saucelabs.mydemoapp.android.view.activities.SplashActivity",
  "appium:noReset": false
}
```

6. Seleccionar Start Session.

Finalizar la sesión de Inspector antes de ejecutar las pruebas automatizadas para evitar conflictos entre sesiones.

### 6.11. Instalar IntelliJ IDEA (opcional)

El proyecto fue desarrollado utilizando IntelliJ IDEA.

Descarga oficial:

https://www.jetbrains.com/idea/download/

Para abrir el proyecto:

1. Iniciar IntelliJ IDEA.
2. Seleccionar Open.
3. Seleccionar la carpeta raíz del repositorio.
4. Configurar Java 21 como Project SDK.
5. Permitir que Maven importe las dependencias declaradas en pom.xml.

También es posible ejecutar todo el proyecto directamente desde la terminal sin utilizar un IDE.

---

## 7. Descargar el proyecto

Una vez instaladas las herramientas necesarias, descargar el código fuente.

1. Ingresar al repositorio de GitHub donde se encuentra este proyecto.
2. Seleccionar Code.
3. Copiar la URL HTTPS.
4. Abrir una terminal en la ubicación donde se desea almacenar el proyecto.
5. Ejecutar:

```bash
git clone https://github.com/PinguiPau/avl-qa-automation-challenge.git
```

URL del repositorio: https://github.com/PinguiPau/avl-qa-automation-challenge

Ingresar a la carpeta descargada:

```bash
cd avl-qa-automation-challenge
```

Verificar que se encuentren los archivos pom.xml y README.md y las carpetas src y api.

---

## 8. Configuración y ejecución de pruebas móviles

### 8.1. Verificar el entorno

Desde la raíz del proyecto, comprobar:

```bash
java -version
mvn -version
node -v
appium --version
appium driver list --installed
adb devices
```

Verificar que:

- Java 21 se encuentre configurado.
- Maven utilice Java 21.
- Appium Server esté instalado.
- UiAutomator2 esté disponible.
- El emulador aparezca con estado device.
- Sauce Labs My Demo App esté instalada.

### 8.2. Iniciar el emulador

Abrir Android Studio y ejecutar el dispositivo virtual Android 14 creado anteriormente.

Esperar hasta que el sistema operativo termine de iniciar.

Comprobar:

```bash
adb devices
```

### 8.3. Iniciar Appium Server

Abrir una primera terminal y ejecutar:

```bash
appium
```

El servidor debe iniciar utilizando el puerto 4723.

Dirección de conexión:

```text
http://127.0.0.1:4723
```

Mantener esta terminal abierta durante toda la ejecución de las pruebas móviles.

Opcionalmente, verificar el estado del servidor desde el navegador:

```text
http://127.0.0.1:4723/status
```

La respuesta debe indicar que Appium está disponible para recibir sesiones.

### 8.4. Configuración del driver

La configuración se encuentra centralizada en:

```text
src/test/java/com/avl/qa/config/DriverFactory.java
```

Los principales parámetros utilizados son:

| Parámetro | Valor |
|---|---|
| platformName | Android |
| deviceName | Android Emulator |
| automationName | UiAutomator2 |
| appPackage | com.saucelabs.mydemoapp.android |
| appActivity | com.saucelabs.mydemoapp.android.view.activities.SplashActivity |
| noReset | false |
| Server URL | http://127.0.0.1:4723 |

La configuración noReset=false permite que Appium aplique su comportamiento de restablecimiento de la aplicación, favoreciendo la independencia entre las pruebas.

La aplicación debe estar instalada previamente en el emulador.

### 8.5. Configuración de datos de prueba

Los datos se encuentran en:

```text
src/test/resources/testdata/mobile-test-data.properties
```

Este archivo contiene los usuarios de demostración, mensajes esperados, nombre del producto, precio y cantidades utilizadas durante la automatización.

Ejemplo:

```properties
login.valid.username=bod@example.com
login.valid.password=10203040
login.locked.username=alice@example.com
login.locked.password=10203040
login.error.locked=Sorry this user has been locked out.
login.error.empty.username=Username is required
product.name=Sauce Labs Backpack
product.price=29.99
cart.initial.quantity=1
cart.updated.quantity=2
```

Las credenciales utilizadas corresponden a usuarios públicos de demostración de la aplicación y no representan cuentas personales ni credenciales de producción.

### 8.6. Verificar la conexión con Appium

Mantener el emulador y Appium Server activos.

Abrir una segunda terminal en la raíz del proyecto.

Ejecutar:

```bash
mvn test "-Dtest=ConnectionTest"
```

Esta prueba permite verificar la creación de una sesión de Appium y la conexión con la aplicación Android.

### 8.7. Verificar la lectura de datos

Ejecutar:

```bash
mvn test "-Dtest=TestDataReaderTest"
```

Estas pruebas permiten comprobar el funcionamiento de la clase encargada de cargar los datos externos.

### 8.8. Ejecutar todas las pruebas funcionales móviles

Desde la raíz del proyecto, ejecutar:

```bash
mvn clean test "-Dtest=LoginTest,CatalogTest,CartTest"
```

Descripción del comando:

- mvn: ejecuta Apache Maven.
- clean: elimina los archivos generados durante ejecuciones anteriores.
- test: compila y ejecuta las pruebas.
- Dtest: selecciona las clases de prueba que se desean ejecutar.

Este comando ejecuta los cinco casos funcionales móviles.

Durante la primera ejecución, Maven descargará automáticamente las dependencias necesarias.

### 8.9. Ejecutar pruebas individuales

Pruebas de inicio de sesión:

```bash
mvn test "-Dtest=LoginTest"
```

Prueba de navegación del catálogo:

```bash
mvn test "-Dtest=CatalogTest"
```

Prueba del carrito de compras:

```bash
mvn test "-Dtest=CartTest"
```

### 8.10. Ejecutar la suite Java completa

Para ejecutar las pruebas funcionales y las verificaciones técnicas auxiliares:

```bash
mvn clean test
```

Este comando incluye las pruebas de conexión y lectura de datos, además de los cinco escenarios funcionales móviles.

### 8.11. Finalizar la ejecución

Una vez finalizadas las pruebas:

1. Verificar los resultados en la terminal.
2. Generar el reporte HTML si se requiere.
3. Detener Appium Server mediante Ctrl + C.
4. Cerrar el emulador Android.

---

## 9. Configuración y ejecución de pruebas API REST

La automatización API utiliza el servicio público DummyJSON.

Sitio oficial:

https://dummyjson.com/

Documentación de productos:

https://dummyjson.com/docs/products

No se requiere iniciar Appium Server, Android Studio ni un emulador para ejecutar este módulo.

### 9.1. Ingresar al módulo API

Desde la raíz del proyecto:

```bash
cd api
```

### 9.2. Instalar las dependencias

Ejecutar:

```bash
npm ci
```

Este comando instala las dependencias utilizando las versiones exactas registradas en package-lock.json.

Las principales dependencias son:

- @playwright/test.
- ajv.

Verificar la instalación:

```bash
npx playwright --version
npm ls --depth=0
```

No es necesario ejecutar npx playwright install, debido a que las pruebas utilizan el contexto de peticiones HTTP de Playwright y no requieren navegadores.

### 9.3. Configurar las variables de entorno

El archivo .env.example contiene la configuración necesaria para ejecutar las pruebas.

Crear una copia de este archivo con el nombre .env.

Desde PowerShell:

```powershell
Copy-Item .env.example .env
```

Desde CMD:

```cmd
copy .env.example .env
```

Desde Linux o macOS:

```bash
cp .env.example .env
```

El contenido del archivo debe ser:

```dotenv
BASE_URL=https://dummyjson.com
MAX_RESPONSE_TIME=1500
```

Descripción de las variables:

| Variable | Descripción |
|---|---|
| BASE_URL | URL base del servicio API |
| MAX_RESPONSE_TIME | Tiempo máximo de respuesta permitido en milisegundos |

El archivo .env se encuentra excluido del control de versiones mediante .gitignore.

### 9.4. Configuración de Playwright

La configuración general se encuentra en:

```text
api/playwright.config.js
```

Este archivo define:

- Directorio de pruebas.
- URL base del servicio.
- Encabezados HTTP predeterminados.
- Tiempo máximo de ejecución por prueba.
- Cantidad de workers.
- Política de reintentos.
- Generación de reportes HTML.
- Directorio de resultados.

Se utiliza un worker y no se habilitan reintentos automáticos, con el objetivo de mantener una ejecución controlada y evitar ocultar posibles fallos mediante reejecuciones.

### 9.5. Configuración de datos de prueba

Los datos se encuentran en:

```text
api/testdata/products.data.json
```

Contenido:

```json
{
  "existingProductId": 1,
  "nonExistingProductId": 999999,
  "newProduct": {
    "title": "QA Automation Product",
    "price": 49.99
  }
}
```

Durante la prueba de creación de productos, se genera dinámicamente un título mediante una marca de tiempo, evitando reutilizar exactamente el mismo dato en cada ejecución.

### 9.6. Configuración de JSON Schema

El esquema utilizado para validar la estructura de los productos se encuentra en:

```text
api/schemas/product.schema.json
```

El esquema valida la presencia y el tipo de dato de las siguientes propiedades:

| Propiedad | Tipo |
|---|---|
| id | integer |
| title | string |
| description | string |
| price | number |
| category | string |
| stock | integer |

La validación se realiza mediante la biblioteca AJV.

### 9.7. Ejecutar todas las pruebas API

Desde el directorio api:

```bash
npx playwright test
```

Este comando ejecuta los cinco escenarios de automatización API y genera el reporte HTML.

### 9.8. Ejecutar pruebas individuales

Consulta exitosa:

```bash
npx playwright test -g "API-001"
```

Creación de un producto:

```bash
npx playwright test -g "API-002"
```

Consulta de un producto inexistente:

```bash
npx playwright test -g "API-003"
```

Validación de JSON Schema:

```bash
npx playwright test -g "API-004"
```

Validación del tiempo de respuesta:

```bash
npx playwright test -g "API-005"
```

### 9.9. Endpoints utilizados

| Método | Endpoint | Propósito |
|---|---|---|
| GET | /products/1 | Consultar un producto existente |
| POST | /products/add | Simular la creación de un producto |
| GET | /products/999999 | Consultar un producto inexistente |

---

## 10. Casos de prueba

El diseño detallado de los casos de prueba se encuentra en:

[TEST_CASES.md](TEST_CASES.md)

El documento incluye identificadores, títulos, precondiciones, pasos, resultados esperados, prioridades y estado de automatización.

### 10.1. Casos móviles

| ID | Escenario | Prioridad |
|---|---|---|
| MOB-001 | Inicio de sesión exitoso | Alta |
| MOB-002 | Inicio de sesión con usuario bloqueado | Alta |
| MOB-003 | Validación de usuario obligatorio | Media |
| MOB-004 | Navegación desde el catálogo al detalle de un producto | Alta |
| MOB-005 | Modificación de cantidades y validación del carrito | Alta |

### 10.2. Casos API REST

| ID | Escenario | Prioridad |
|---|---|---|
| API-001 | Consulta exitosa de un producto | Alta |
| API-002 | Creación exitosa de un producto | Alta |
| API-003 | Consulta de un producto inexistente | Alta |
| API-004 | Validación de JSON Schema | Alta |
| API-005 | Validación del tiempo de respuesta | Media |

### 10.3. Resumen de cobertura

| Módulo | Casos diseñados | Casos implementados |
|---|---|---|
| Automatización móvil | 5 | 5 |
| Automatización API | 5 | 5 |
| Total | 10 | 10 |

Adicionalmente, el proyecto incluye pruebas técnicas auxiliares para verificar la conexión con Appium y el funcionamiento del lector de datos.

Estas verificaciones no forman parte de los diez casos principales.

### 10.4. Resultados de ejecución local

| Suite | Ejecutadas | Exitosas | Fallos |
|---|---:|---:|---:|
| Móvil funcional | 5 | 5 | 0 |
| Verificaciones técnicas Java | 3 | 3 | 0 |
| API REST | 5 | 5 | 0 |
| **Total** | **13** | **13** | **0** |

La suite Java completa finalizó con `BUILD SUCCESS`, ocho pruebas ejecutadas, cero fallos, cero errores y cero omitidas. En la ejecución local registrada de API-005 se observó un tiempo de respuesta de 209.06 ms, inferior al límite de 1500 ms. Este valor corresponde a una medición puntual, no a una garantía de rendimiento futuro.

---

## 11. Generación y visualización de reportes

### 11.1. Reporte HTML de pruebas móviles

El proyecto utiliza Maven Surefire Report Plugin para generar reportes HTML.

Desde la raíz del proyecto, ejecutar primero:

```bash
mvn clean test "-Dtest=LoginTest,CatalogTest,CartTest"
```

Posteriormente:

```bash
mvn surefire-report:report-only
```

El reporte se genera en:

```text
target/reports/surefire.html
```

Para abrirlo desde PowerShell:

```powershell
Start-Process .\target\reports\surefire.html
```

Desde CMD:

```cmd
start target\reports\surefire.html
```

También puede abrirse directamente desde el explorador de archivos utilizando un navegador.

El reporte contiene:

- Cantidad total de pruebas.
- Pruebas exitosas.
- Fallos.
- Errores.
- Pruebas omitidas.
- Porcentaje de éxito.
- Tiempo de ejecución.
- Resultados individuales.

Los resultados originales de Maven se encuentran en:

```text
target/surefire-reports/
```

Si la ejecución presenta fallos, el reporte puede generarse igualmente ejecutando el comando report-only por separado.

### 11.2. Reporte HTML de pruebas API

Desde la carpeta api, ejecutar:

```bash
npx playwright test
```

Posteriormente:

```bash
npx playwright show-report reports/html
```

Playwright iniciará un servidor local para visualizar el reporte en el navegador.

El reporte contiene:

- Resultados generales.
- Estado de cada escenario.
- Duración de las pruebas.
- Información sobre errores.
- Resultados de las aserciones.
- Salida de consola asociada a las pruebas.

Ubicación del reporte:

```text
api/reports/html/index.html
```

Ubicación de los resultados adicionales:

```text
api/reports/test-results/
```

Para detener el servidor del reporte, presionar Ctrl + C.

### 11.3. Evidencias de diagnóstico móvil

La clase `BasePage.java` incorpora captura de evidencias ante fallos de interacción. Los archivos de diagnóstico generados se almacenan en `target/evidence/`. El workflow móvil conserva estas evidencias cuando existen, junto con los resultados de Surefire y los registros `appium.log` y `android-logcat.log`. Las evidencias incluyen capturas PNG, jerarquías XML y archivos TXT de contexto ante errores de tiempo de espera. Logcat permite investigar incidentes del sistema Android, incluso cuando las pruebas finalizan correctamente.

### 11.4. Consideraciones sobre los reportes

Los reportes se generan automáticamente durante las ejecuciones correspondientes y no se almacenan directamente en el repositorio.

Esta decisión permite evitar archivos generados innecesarios y mantener actualizado el resultado de cada ejecución.

---

## 12. Integración continua con GitHub Actions

El proyecto incluye dos workflows independientes para automatizar la ejecución de las pruebas.

### 12.1. Workflow API

Archivo:

```text
.github/workflows/api-tests.yml
```

Proceso configurado:

1. Descargar el código fuente del repositorio.
2. Configurar Node.js 24.
3. Instalar las dependencias mediante npm ci.
4. Crear el archivo .env a partir de .env.example.
5. Ejecutar las pruebas API con Playwright.
6. Almacenar el reporte HTML como artifact.

Nombre del artifact:

```text
api-test-report
```

### 12.2. Workflow móvil

Archivo:

```text
.github/workflows/mobile-tests.yml
```

Proceso configurado:

1. Descargar el código fuente.
2. Configurar Java 21 y Maven.
3. Configurar Node.js 24.
4. Habilitar la aceleración KVM.
5. Instalar Appium Server.
6. Instalar UiAutomator2.
7. Descargar el APK oficial de Sauce Labs.
8. Crear e iniciar un emulador Android API 34 con imagen AOSP y arranque limpio.
9. Verificar que Android haya completado el arranque y enviar un evento de desbloqueo.
10. Iniciar la captura de registros mediante ADB Logcat.
11. Instalar la aplicación mediante ADB.
12. Iniciar Appium Server.
13. Verificar la disponibilidad del servidor.
14. Ejecutar los cinco escenarios funcionales móviles.
15. Generar el reporte HTML.
16. Almacenar los reportes, evidencias de diagnóstico disponibles y logs como artifacts.

Configuración del emulador en integración continua:

```yaml
api-level: 34
target: default
arch: x86_64
profile: pixel_6
disable-animations: true
emulator-options: -no-window -gpu swiftshader_indirect -no-snapshot -noaudio -no-boot-anim -wipe-data
```

Se verifica adicionalmente `sys.boot_completed` con un límite de 120 segundos y se captura `android-logcat.log` durante la ejecución. Esta configuración se introdujo para mitigar el bloqueo causado por una ventana ANR de Pixel Launcher. No se modificaron los escenarios, localizadores ni esperas explícitas de 10 segundos, y no se añadieron reintentos automáticos.

Nombre del artifact:

```text
mobile-test-report
```

### 12.3. Eventos de ejecución

Los workflows están configurados para ejecutarse mediante:

| Evento | Descripción |
|---|---|
| push | Cuando se publican cambios en el repositorio |
| pull_request | Cuando se genera o actualiza una solicitud de integración |
| workflow_dispatch | Cuando se inicia una ejecución manual |

### 12.4. Ejecutar los workflows manualmente

Una vez publicado el repositorio:

1. Ingresar al repositorio en GitHub.
2. Seleccionar la pestaña Actions.
3. Seleccionar el workflow correspondiente.
4. Seleccionar Run workflow.
5. Elegir la rama del proyecto.
6. Confirmar la ejecución.
7. Esperar a que finalice el proceso.

### 12.5. Consultar los resultados

Desde la pestaña Actions:

1. Seleccionar una ejecución.
2. Seleccionar el job correspondiente.
3. Revisar el estado de cada paso.
4. Consultar los logs en caso de error.
5. Revisar el resultado general de la ejecución.

### 12.6. Descargar los reportes

Una vez finalizada una ejecución que haya generado evidencias:

1. Ingresar al resumen de la ejecución.
2. Buscar la sección Artifacts.
3. Descargar api-test-report o mobile-test-report.
4. Extraer completamente el archivo ZIP, conservando la estructura de carpetas y los recursos CSS, JavaScript e imágenes.
5. Abrir el reporte HTML correspondiente: `index.html` para API o `target/reports/surefire.html` para móvil.

El artifact móvil incluye `target/reports/`, `target/surefire-reports/`, `target/evidence/` (cuando se generan evidencias) `appium.log` y `android-logcat.log`. No abrir el HTML directamente desde el ZIP, ya que podrían no cargarse sus recursos visuales.

Los artifacts tienen un periodo de retención configurado de 14 días.

La ejecución de los workflows no requiere que el computador local permanezca encendido.

### 12.7. Versiones de las acciones

| Acción | Versión |
|---|---|
| actions/checkout | v5 |
| actions/setup-java | v5 |
| actions/setup-node | v5 |
| actions/upload-artifact | v6 |
| reactivecircus/android-emulator-runner | v2 |

Las acciones oficiales se actualizaron para resolver las advertencias relacionadas con la obsolescencia de Node.js 20 en los runners.

### 12.8. Resultados de integración continua

Resultados de referencia del 8 de diciembre de 2026, rama `main`:

| Workflow | Ejecución | Estado | Duración total | Commit |
|---|---|---|---|---|
| API Automation Tests | #4 | Exitoso | 28 s | `020ef5c` |
| Mobile Automation Tests | #4 | Exitoso | 4 min 12 s | `020ef5c` |
| API Automation Tests | #6 | Exitoso | 13 s | `6eadc9e` |
| Mobile Automation Tests | #6 | Exitoso | 2 min 54 s | `6eadc9e` |
| Mobile Automation Tests | #7 | Exitoso | 2 min 43 s | `6eadc9e` |
| Mobile Automation Tests | #8 | Exitoso | 2 min 43 s | `6eadc9e` |

En la ejecución móvil #8 se verificaron cinco pruebas exitosas, cero fallos, cero errores y cero omitidas. El reporte Surefire registró 56.99 segundos de ejecución acumulada de pruebas. En los registros Logcat revisados de esta ejecución no se encontraron indicadores del ANR anterior ni coincidencias de `FATAL EXCEPTION`.

### 12.9. Evolución de los workflows

| Ejecución | API | Móvil | Observación |
|---|---|---|---|
| #1 | Exitoso | Fallido | Primera ejecución de integración continua |
| #2 | Exitoso | Exitoso | Incorporación de evidencias de diagnóstico y artifacts |
| #3 | Exitoso | Exitoso | Actualización de acciones; persistía una advertencia móvil de upload-artifact |
| #4 | Exitoso | Exitoso | Migración de upload-artifact; sin anotaciones visibles en el resumen móvil |
| #5 | No detallado aquí | Fallido | Ventana ANR de Pixel Launcher bloqueó las interacciones móviles |
| #6 | Exitoso | Exitoso | Migración a AOSP y mejoras de diagnóstico |
| #7 | — | Exitoso | Segunda validación móvil manual |
| #8 | — | Exitoso | Tercera validación móvil manual y revisión de evidencias |

Las ejecuciones manuales #7 y #8 corresponden al workflow móvil, no a nuevas ejecuciones de API.

### 12.10. Validación de estabilidad del entorno móvil

| Indicador | Resultado |
|---|---:|
| Ejecuciones consecutivas exitosas con AOSP | 3 de 3 |
| Tiempo promedio del workflow con AOSP | 166.67 s |
| Tiempo de referencia con Google APIs (#4) | 252 s |
| Reducción observada | 33.9% |

La causa inmediata del incidente fue una ventana ANR de Pixel Launcher superpuesta sobre la aplicación. La causa interna del ANR no se determinó de manera concluyente. La mitigación fue validada para el alcance de los cinco escenarios móviles, sin cambios en las pruebas ni reintentos automáticos.

La comparación de tiempos es descriptiva, no una prueba controlada de rendimiento. Se realizaron varios cambios simultáneamente y no puede atribuirse toda la mejora exclusivamente a AOSP.

El diagnóstico, las evidencias, los cambios y las limitaciones se documentan en [TROUBLESHOOTING.md](TROUBLESHOOTING.md).

El historial conserva las ejecuciones fallidas y las mejoras posteriores. Los resultados corresponden a ejecuciones específicas y pueden variar en futuras ejecuciones.

Consultar ejecuciones: https://github.com/PinguiPau/avl-qa-automation-challenge/actions

---

## 13. Seguridad y gestión de dependencias

Durante el desarrollo se consideraron buenas prácticas relacionadas con la seguridad y el mantenimiento de dependencias.

Entre las medidas implementadas se encuentran:

- Exclusión de archivos .env mediante .gitignore.
- Uso de datos públicos de demostración.
- Gestión de dependencias Java mediante Maven.
- Gestión de dependencias JavaScript mediante npm.
- Uso de package-lock.json para instalaciones reproducibles.
- Descarga del APK desde el repositorio oficial.
- Uso de permisos de lectura para los workflows.
- Conservación de la validación de certificados HTTPS.
- Revisión de vulnerabilidades mediante npm audit.

Para consultar vulnerabilidades conocidas de las dependencias JavaScript:

```bash
cd api
npm audit
```

Durante la selección de herramientas se identificaron vulnerabilidades en las dependencias de Newman. Como medida de mitigación, se decidió utilizar Playwright para la automatización API. La auditoría npm registrada después del cambio reportó cero vulnerabilidades conocidas. Este resultado corresponde a las dependencias JavaScript auditadas en ese momento y no garantiza la ausencia de vulnerabilidades futuras ni cubre todas las dependencias Java.

El análisis y las decisiones relacionadas con seguridad se encuentran documentados en:

[SECURITY_NOTES.md](SECURITY_NOTES.md)

---

## 14. Uso de inteligencia artificial

Durante el desarrollo del proyecto se utilizó inteligencia artificial como herramienta de apoyo para:

- Comprender conceptos de automatización.
- Diseñar la arquitectura del proyecto.
- Analizar errores de configuración.
- Identificar alternativas de implementación.
- Revisar buenas prácticas.
- Apoyar la elaboración de documentación.

Las recomendaciones fueron revisadas y contrastadas mediante la implementación y ejecución de pruebas.

Los ejemplos de uso, errores identificados y acciones correctivas se encuentran documentados en:

[AI_USAGE.md](AI_USAGE.md)

---

## 15. Limitaciones y consideraciones

### 15.1. Aplicación móvil de demostración

Sauce Labs My Demo App es una aplicación diseñada para practicar automatización de pruebas.

Durante la exploración se identificó que determinadas combinaciones de credenciales no válidas pueden permitir el acceso.

Por esta razón, el escenario negativo de inicio de sesión utiliza un usuario bloqueado conocido, cuyo comportamiento permite validar de manera reproducible el mensaje de error esperado.

No se asume que la aplicación implemente un sistema de autenticación equivalente al de un entorno productivo.

### 15.2. Persistencia de datos en DummyJSON

DummyJSON es una API pública diseñada para realizar pruebas y simulaciones.

La operación POST /products/add simula la creación de un producto y devuelve una respuesta con los datos enviados y un identificador.

Sin embargo, el recurso creado no se almacena permanentemente en el servidor.

Por esta razón, la prueba valida el código de estado HTTP y el contenido de la respuesta, sin asumir que el recurso pueda consultarse posteriormente.

### 15.3. Tiempo de respuesta

El escenario API-005 verifica que el tiempo de respuesta observado sea inferior a 1500 milisegundos.

El resultado puede verse afectado por:

- Condiciones de la conexión a internet.
- Disponibilidad del servicio público.
- Latencia de red.
- Ubicación geográfica del entorno de ejecución.
- Carga del servidor.

Esta validación corresponde a una comprobación individual del tiempo de respuesta y no constituye una prueba de carga o estrés.

### 15.4. Entorno móvil

La automatización fue desarrollada para Android 14, API Level 34, utilizando la versión 2.3.0 de Sauce Labs My Demo App.

El uso de otras versiones de Android o de la aplicación podría requerir ajustes en los localizadores, capacidades o tiempos de espera.

### 15.5. Integración continua

Los workflows están configurados para reproducir los entornos de ejecución móvil y API.

Ambos workflows finalizaron exitosamente en la ejecución de referencia #6. El workflow móvil obtuvo tres ejecuciones consecutivas exitosas (#6, #7 y #8) después de aplicar la mitigación descrita en la sección 12. La revisión detallada de Logcat corresponde únicamente a la ejecución #8. Estos resultados no garantizan la ausencia de futuros incidentes del entorno. Consultar [TROUBLESHOOTING.md](TROUBLESHOOTING.md) para conocer el análisis y sus limitaciones.

Las diferencias entre un entorno local Windows y los runners Linux pueden requerir ajustes adicionales.

---

## 16. Solución de problemas frecuentes

### Appium no se reconoce como comando

Verificar la instalación:

```bash
npm list -g --depth=0
```

Consultar la ubicación de los ejecutables globales de npm:

```bash
npm config get prefix
```

Comprobar que la ubicación correspondiente esté incluida en la variable Path.

Cerrar y abrir nuevamente la terminal.

### ADB no se reconoce como comando

Verificar que Android SDK Platform-Tools esté instalado.

Comprobar que la carpeta platform-tools esté incluida en la variable Path.

### El emulador no aparece en ADB

Ejecutar:

```bash
adb kill-server
adb start-server
adb devices
```

Verificar que el emulador haya terminado de iniciar.

### Error de conexión con Appium

Verificar que:

- Appium Server esté ejecutándose.
- El puerto configurado sea 4723.
- El emulador esté conectado.
- UiAutomator2 esté instalado.
- No exista una sesión activa de Appium Inspector que interfiera con la ejecución.

Consultar:

```text
http://127.0.0.1:4723/status
```

### La aplicación no se encuentra instalada

Verificar:

```bash
adb shell pm list packages com.saucelabs.mydemoapp.android
```

Si no se obtiene ningún resultado, instalar nuevamente el APK.

### Errores de dependencias Java

Verificar la versión de Java:

```bash
mvn -version
```

Consultar el árbol de dependencias:

```bash
mvn dependency:tree
```

El proyecto utiliza Selenium BOM para mantener alineadas las versiones de los componentes de Selenium y evitar incompatibilidades entre dependencias transitivas.

### Playwright no encuentra las dependencias

Ingresar al directorio api y ejecutar:

```bash
npm ci
```

### Playwright no encuentra el archivo .env

Verificar que el archivo se encuentre dentro del directorio api.

Desde PowerShell:

```powershell
Copy-Item .env.example .env
```

Ejecutar nuevamente:

```bash
npx playwright test
```

### Las pruebas móviles fallan por TimeoutException en GitHub Actions

Descargar y extraer el artifact `mobile-test-report`. Revisar las capturas PNG, jerarquías XML y archivos TXT de `target/evidence/` cuando existan, junto con `appium.log`, `android-logcat.log` y los resultados de Surefire.

Comprobar si existe una ventana del sistema operativo, un ANR u otro bloqueo antes de modificar localizadores, tiempos de espera o políticas de reintento.

El incidente de Pixel Launcher y su mitigación mediante AOSP y mejoras del entorno se encuentran documentados en [TROUBLESHOOTING.md](TROUBLESHOOTING.md).

### El reporte móvil no aparece

Verificar que se hayan ejecutado las pruebas y posteriormente:

```bash
mvn surefire-report:report-only
```

Desde PowerShell, buscar los reportes generados:

```powershell
Get-ChildItem .\target -Recurse -Filter "*.html"
```

### El reporte móvil se visualiza sin estilos

Si se descargó desde GitHub Actions, extraer todo el ZIP antes de abrir `surefire.html`. Mantener las carpetas de recursos junto al HTML, sin mover únicamente el archivo del reporte.

### El reporte API no aparece

Verificar que las pruebas se hayan ejecutado desde el directorio api.

Ejecutar:

```bash
npx playwright show-report reports/html
```

### La prueba de tiempo de respuesta falla

Consultar el tiempo registrado durante la ejecución y verificar la disponibilidad de DummyJSON y la conexión a internet.

No modificar el límite establecido únicamente para obtener un resultado exitoso, debido a que el objetivo de la prueba es identificar incumplimientos del criterio definido.

---

## 17. Guía rápida de ejecución

Esta sección resume los comandos principales para un entorno que ya cuenta con todas las herramientas instaladas.

### Pruebas móviles

Terminal 1:

```bash
appium
```

Terminal 2, desde la raíz del proyecto:

```bash
adb devices
mvn clean test "-Dtest=LoginTest,CatalogTest,CartTest"
mvn surefire-report:report-only
```

Abrir el reporte desde PowerShell:

```powershell
Start-Process .\target\reports\surefire.html
```

El emulador debe estar iniciado y la aplicación instalada previamente.

### Pruebas API

Desde la raíz del proyecto, utilizando PowerShell:

```powershell
cd api
npm ci
Copy-Item .env.example .env
npx playwright test
npx playwright show-report reports/html
```

---

## 18. Referencias

- Appium: https://appium.io/docs/en/latest/
- UiAutomator2: https://github.com/appium/appium-uiautomator2-driver
- Appium Inspector: https://github.com/appium/appium-inspector
- Android Studio: https://developer.android.com/studio
- Android Debug Bridge: https://developer.android.com/tools/adb
- Sauce Labs My Demo App: https://github.com/saucelabs/my-demo-app-android
- Apache Maven: https://maven.apache.org/
- Maven Surefire: https://maven.apache.org/surefire/
- JUnit 5: https://junit.org/junit5/
- Selenium: https://www.selenium.dev/documentation/
- Playwright API Testing: https://playwright.dev/docs/api-testing
- DummyJSON: https://dummyjson.com/docs
- AJV: https://ajv.js.org/
- JSON Schema: https://json-schema.org/
- GitHub Actions: https://docs.github.com/en/actions
- Android Emulator Runner: https://github.com/ReactiveCircus/android-emulator-runner
- Android Open Source Project: https://source.android.com/
- Android ANR: https://developer.android.com/topic/performance/vitals/anr
- Android Logcat: https://developer.android.com/tools/logcat

---

## 19. Autor

**Paula Sepulveda**

Estudiante de Ingeniería de Software | Analista QA Junior

Con conocimientos en pruebas funcionales, automatización de pruebas móviles y web, validación de servicios API REST, diseño de casos de prueba y metodologías ágiles.

LinkedIn: https://www.linkedin.com/in/paulasepulvedah/

Proyecto desarrollado como parte de la prueba técnica para Ingeniero QA Automatización Junior de AVL Mobility Solutions.

