
# Uso de inteligencia artificial

## 1. Herramienta utilizada

**ChatGPT — OpenAI**

Durante el desarrollo de la prueba técnica utilicé ChatGPT como herramienta de apoyo para el aprendizaje, diseño, implementación, documentación y resolución de problemas técnicos.

Su utilización estuvo orientada a comprender los conceptos necesarios para construir una solución de automatización mantenible, organizada y reproducible.

---

## 2. Propósito y alcance

La inteligencia artificial fue utilizada como apoyo en las siguientes actividades:

- Comprensión de los fundamentos de automatización móvil con Appium.
- Configuración del entorno de desarrollo.
- Análisis de compatibilidad entre herramientas y dependencias.
- Diseño de la arquitectura del proyecto mediante Page Object Model (POM).
- Organización y separación de datos de prueba.
- Implementación de métodos reutilizables.
- Comprensión y aplicación de esperas explícitas.
- Diseño e implementación de pruebas API REST con Playwright.
- Validación de respuestas mediante JSON Schema.
- Implementación de validaciones de tiempos de respuesta.
- Generación de reportes HTML.
- Configuración de integración continua mediante GitHub Actions.
- Análisis y resolución de errores técnicos.
- Elaboración de documentación técnica.

Las recomendaciones obtenidas fueron analizadas y contrastadas mediante la implementación del código, la inspección de elementos, la ejecución de comandos y la validación de resultados.

---

## 3. Ejemplos de prompts utilizados

Los siguientes ejemplos reconstruyen consultas realizadas durante el desarrollo a partir de los problemas técnicos identificados. No corresponden a transcripciones literales completas de las conversaciones.

### Prompt 01 – Resolución de incompatibilidades entre dependencias

**Contexto:**

Durante la configuración inicial de la automatización móvil, Maven presentó errores de compilación relacionados con interfaces de Selenium al intentar ejecutar la prueba de conexión con Appium.

**Consulta realizada (reconstruida):**

> Al ejecutar la prueba de conexión con Appium, Maven presenta errores relacionados con org.openqa.selenium.ContextAware y org.openqa.selenium.html5.LocationContext. ¿Por qué ocurre este problema y cómo puedo solucionarlo utilizando las versiones de Appium y Selenium configuradas en el proyecto?

**Respuesta obtenida:**

La inteligencia artificial sugirió analizar las dependencias transitivas del proyecto y verificar si los componentes de Selenium estaban utilizando versiones diferentes.

Como alternativa de solución, recomendó incorporar Selenium BOM dentro de la sección dependencyManagement del archivo pom.xml.

**Aplicación en el proyecto:**

- Revisé los errores de compilación.
- Analicé las dependencias mediante Maven.
- Incorporé Selenium BOM.
- Verifiqué la alineación de las versiones de Selenium.
- Ejecuté nuevamente la prueba de conexión.

**Resultado:**

La prueba de conexión con Appium se ejecutó correctamente después de aplicar la solución.

**Aprendizaje:**

Comprendí el funcionamiento de las dependencias transitivas y la importancia de mantener versiones compatibles entre las bibliotecas utilizadas en un proyecto de automatización.

---

### Prompt 02 – Resolución de errores en la lectura de datos de prueba

**Contexto:**

Durante la implementación de la clase TestDataReader, se presentaron errores relacionados con la ubicación y carga del archivo de propiedades que contiene los datos de prueba.

Los errores identificados incluían:

- Archivo de datos no encontrado.
- ExceptionInInitializerError.
- NoClassDefFoundError.

**Consulta realizada (reconstruida):**

> Al ejecutar las pruebas de TestDataReader, se presenta un error indicando que el archivo de datos no fue encontrado, seguido de ExceptionInInitializerError y NoClassDefFoundError. ¿Por qué ocurre este problema y cómo debo organizar el archivo de propiedades para que Java pueda cargarlo correctamente?

**Respuesta obtenida:**

La inteligencia artificial explicó la relación entre el classpath de Java, la carpeta de recursos de Maven y la carga de archivos mediante getResourceAsStream.

También recomendó verificar que el archivo de propiedades estuviera ubicado dentro de la estructura de recursos correspondiente.

**Aplicación en el proyecto:**

- Revisé la estructura de carpetas.
- Identifiqué que el archivo de datos no se encontraba en la ubicación esperada.
- Corregí su ubicación dentro de src/test/resources/testdata.
- Verifiqué la ruta utilizada por TestDataReader.
- Ejecuté nuevamente las pruebas de lectura de datos.

**Resultado:**

Las dos pruebas de TestDataReader se ejecutaron correctamente después de corregir la ubicación del archivo.

**Aprendizaje:**

Comprendí cómo Maven administra los recursos del proyecto, cómo Java accede a archivos mediante el classpath y por qué un error durante la inicialización de una clase puede generar errores adicionales.

---

## 4. Errores identificados y corregidos

Durante el desarrollo se identificaron recomendaciones generadas por inteligencia artificial que requirieron ajustes o correcciones.

### Corrección de error 01 – Configuración de variables de entorno

**Herramienta utilizada:** ChatGPT.

**Sugerencia inicial:**

Configurar las rutas del Android SDK en la variable Path utilizando referencias a `%ANDROID_HOME%`.

**Problema identificado:**

Después de aplicar la configuración, Windows no reconocía los comandos `adb`, `emulator` y `sdkmanager`.

**Diagnóstico:**

Ejecuté ADB utilizando su ruta completa y comprobé que estaba instalado correctamente.

Posteriormente, revisé el contenido de Path mediante el siguiente comando desde CMD:

```cmd
echo %PATH%
```

Identifiqué que las referencias a `%ANDROID_HOME%` no se estaban expandiendo correctamente en mi entorno.

**Solución:**

Reemplacé las referencias por las rutas absolutas de las carpetas correspondientes, conservando la variable ANDROID_HOME.

**Validación:**

Ejecuté los siguientes comandos:

```bash
adb version
emulator -version
sdkmanager --version
```

**Resultado:**

Los tres comandos se ejecutaron correctamente.

**Aprendizaje:**

Comprendí la importancia de verificar las sugerencias generadas por IA, diagnosticar los errores mediante la terminal y diferenciar los problemas de instalación de los problemas de configuración.

---

### Corrección de error 02 – Configuración de dependencias de Appium y Selenium

**Herramienta utilizada:** ChatGPT.

**Sugerencia inicial:**

Configurar el archivo `pom.xml` utilizando Appium Java Client 9.4.0 y Selenium 4.28.1, sin establecer un control centralizado de las versiones de las dependencias transitivas.

**Problema identificado:**

Al ejecutar la primera prueba de conexión, Maven presentó errores de compilación relacionados con las siguientes interfaces de Selenium:

- `org.openqa.selenium.ContextAware`
- `org.openqa.selenium.html5.LocationContext`

**Diagnóstico:**

Analicé los errores de compilación y, con apoyo de la inteligencia artificial, revisé la compatibilidad entre Appium y Selenium.

Se identificó un posible conflicto en la resolución de las versiones de las dependencias transitivas.

**Solución:**

Incorporé `selenium-bom` dentro de la sección `dependencyManagement` del archivo `pom.xml`, permitiendo mantener alineadas las versiones de los componentes de Selenium.

**Validación:**

Verifiqué las dependencias mediante los siguientes comandos:

```bash
mvn dependency:tree "-Dincludes=org.seleniumhq.selenium"
mvn clean test "-Dtest=ConnectionTest"
```

**Resultado:**

Se confirmó la alineación de las versiones y la ejecución exitosa de la prueba de conexión con Appium.

| Métrica | Resultado |
|---|---|
| Pruebas ejecutadas | 1 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Tiempo de ejecución | 7.486 segundos |

**Aprendizaje:**

Comprendí la importancia de gestionar las dependencias transitivas, verificar la compatibilidad entre bibliotecas y validar las configuraciones sugeridas por IA mediante pruebas reales.

También aprendí que una compilación exitosa sin clases de prueba no garantiza el correcto funcionamiento de las dependencias al utilizarlas.

---

### Corrección de error 03 – Ubicación del reporte HTML de Maven

**Herramienta utilizada:** ChatGPT.

**Sugerencia inicial:**

Después de configurar Maven Surefire Report Plugin, la inteligencia artificial indicó que el reporte HTML se encontraría en la siguiente ubicación:

```text
target/site/surefire-report.html
```

**Problema identificado:**

Al intentar abrir el archivo mediante PowerShell, se presentó un error indicando que la ruta especificada no existía.

**Diagnóstico:**

Verifiqué que las pruebas se habían ejecutado correctamente y que Maven había generado los resultados correspondientes.

En lugar de asumir que el reporte no se había generado, realicé una búsqueda de archivos HTML dentro de la carpeta target.

**Solución:**

Ejecuté el siguiente comando desde PowerShell:

```powershell
Get-ChildItem .\target -Recurse -Filter "*.html" | Select-Object FullName
```

Identifiqué que la ubicación real del reporte generado por la configuración utilizada en el proyecto era:

```text
target/reports/surefire.html
```

Posteriormente, abrí el archivo mediante:

```powershell
Start-Process .\target\reports\surefire.html
```

**Resultado:**

El reporte HTML se abrió correctamente y permitió verificar los resultados de las cinco pruebas funcionales móviles.

| Métrica | Resultado |
|---|---|
| Pruebas ejecutadas | 5 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Porcentaje de éxito | 100% |
| Tiempo total | 51.81 segundos |

**Aprendizaje:**

Comprendí que las rutas de salida de las herramientas pueden variar dependiendo de sus versiones y configuraciones.

También aprendí la importancia de verificar los archivos generados directamente en el sistema, en lugar de asumir que una ruta proporcionada por inteligencia artificial es necesariamente correcta.

---

### Corrección de error 04 – Diferencias entre CMD y PowerShell

**Herramienta utilizada:** ChatGPT.

**Sugerencia inicial:**

Utilizar el siguiente comando para consultar la versión de la aplicación Android instalada:

```powershell
adb shell dumpsys package com.saucelabs.mydemoapp.android | Select-String "versionName|versionCode"
```

**Problema identificado:**

Al ejecutar el comando desde CMD, Windows indicó que Select-String no se reconocía como un comando interno o externo.

**Diagnóstico:**

Identifiqué que Select-String es un comando propio de PowerShell y que la terminal utilizada en ese momento correspondía a CMD.

**Solución:**

Utilicé findstr, que permite filtrar la salida de comandos desde CMD.

```cmd
adb shell dumpsys package com.saucelabs.mydemoapp.android | findstr "versionName versionCode"
```

**Resultado:**

Se obtuvo correctamente la información de la aplicación instalada:

```text
versionCode=27 minSdk=21 targetSdk=31
versionName=2.3.0
```

Esta información permitió definir la versión de la aplicación que se utilizaría en la configuración del workflow móvil de GitHub Actions.

**Aprendizaje:**

Comprendí que las instrucciones proporcionadas por inteligencia artificial deben adaptarse al sistema operativo y al intérprete de comandos utilizado.

---

## 5. Apoyo en la toma de decisiones técnicas

### 5.1. Selección de la herramienta de automatización API

Inicialmente consideré utilizar Newman para ejecutar pruebas API automatizadas.

Durante la instalación de sus dependencias, ejecuté una revisión de vulnerabilidades mediante npm audit.

Los resultados obtenidos motivaron una revisión de las alternativas disponibles para implementar las pruebas API.

Con apoyo de la inteligencia artificial, analicé Playwright como una alternativa que permitía:

- Ejecutar peticiones HTTP sin iniciar un navegador.
- Implementar aserciones sobre códigos de estado y respuestas JSON.
- Gestionar variables de entorno.
- Integrar validaciones mediante JSON Schema.
- Generar reportes HTML.
- Integrar la ejecución con GitHub Actions.

Decidí utilizar Playwright para continuar con la automatización API.

Esta decisión estuvo fundamentada en los resultados del análisis de dependencias y en la capacidad de la herramienta para cumplir los requerimientos de la prueba técnica.

La información detallada se encuentra en:

[SECURITY_NOTES.md](SECURITY_NOTES.md)

---

### 5.2. Selección de localizadores móviles

Durante la automatización móvil utilicé Appium Inspector para identificar los elementos reales de la aplicación.

La inteligencia artificial sirvió como apoyo para comprender las diferencias entre las estrategias de localización y seleccionar alternativas adecuadas.

Se priorizaron:

- Accessibility ID.
- Resource ID.

En situaciones donde varios elementos compartían el mismo identificador, se utilizó XPath relativo para seleccionar el producto correspondiente mediante su nombre.

La selección final de los localizadores se realizó teniendo en cuenta la jerarquía real de los elementos inspeccionados en la aplicación.

---

### 5.3. Diseño de escenarios negativos

Durante la exploración de Sauce Labs My Demo App identifiqué que determinadas combinaciones de credenciales no válidas podían permitir el inicio de sesión.

En lugar de asumir que cualquier credencial incorrecta produciría un error, utilicé un usuario bloqueado conocido para validar el comportamiento negativo.

También incorporé un escenario de validación de campos obligatorios.

Esta decisión se tomó considerando el comportamiento observado directamente en la aplicación y no únicamente las expectativas sugeridas por inteligencia artificial.

---

## 6. Validación humana de las recomendaciones

Para reducir el riesgo de incorporar soluciones incorrectas o incompatibles, apliqué las siguientes actividades de verificación:

- Comprobación de las versiones instaladas mediante comandos de terminal.
- Verificación de variables de entorno.
- Inspección de elementos reales mediante Appium Inspector.
- Ejecución de pruebas de conexión con Appium.
- Análisis del árbol de dependencias de Maven.
- Verificación de la carga de datos externos.
- Ejecución individual de escenarios automatizados.
- Comparación entre resultados esperados y resultados obtenidos.
- Revisión de reportes HTML.
- Análisis de vulnerabilidades de dependencias mediante npm audit.
- Revisión de los archivos incluidos y excluidos del control de versiones.
- Documentación de errores, soluciones y limitaciones identificadas.

La inteligencia artificial fue utilizada como apoyo para analizar posibles soluciones, mientras que las comprobaciones se realizaron mediante herramientas y ejecuciones reales del proyecto.

---

## 7. Uso responsable de inteligencia artificial

Durante el desarrollo consideré los siguientes principios:

### Comprensión del código

Procuré comprender la responsabilidad de las clases, métodos, dependencias y configuraciones implementadas.

### Verificación de resultados

Las recomendaciones fueron contrastadas mediante comandos, pruebas y evidencias obtenidas durante el desarrollo.

### Seguridad de la información

Se utilizaron aplicaciones públicas de demostración y datos de prueba.

No fue necesario proporcionar credenciales personales, información confidencial de empresas ni datos de ambientes productivos.

### Mantenibilidad

Se priorizaron soluciones que permitieran separar responsabilidades, reutilizar código y facilitar futuras modificaciones.

### Transparencia

Se documentaron las recomendaciones incorrectas identificadas, las acciones correctivas realizadas y las limitaciones encontradas durante el desarrollo.

---

## 8. Reflexión y aprendizajes

El uso de inteligencia artificial durante esta prueba técnica me permitió fortalecer mis conocimientos en automatización móvil, pruebas API REST, gestión de dependencias, arquitectura de proyectos e integración continua.

Uno de los principales aprendizajes fue comprender que las respuestas generadas por inteligencia artificial pueden contener errores, asumir configuraciones diferentes o proponer soluciones que requieren ajustes según el entorno utilizado.

Por esta razón, considero fundamental mantener un criterio técnico propio, analizar los mensajes de error, consultar la información disponible y validar cada implementación mediante pruebas reales.

La inteligencia artificial representó una herramienta de apoyo para acelerar el aprendizaje y facilitar la resolución de problemas, pero no sustituyó el proceso de análisis, ejecución y verificación necesario para garantizar la calidad de la solución.

Este proyecto me permitió aplicar conocimientos de aseguramiento de calidad no solamente sobre las aplicaciones bajo prueba, sino también sobre las herramientas, configuraciones y recomendaciones utilizadas durante el desarrollo.
