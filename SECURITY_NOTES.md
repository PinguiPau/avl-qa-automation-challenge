
# Análisis de seguridad de dependencias

## 1. Objetivo

Documentar los riesgos de seguridad identificados durante la selección, instalación y configuración de las herramientas utilizadas en el proyecto de automatización de pruebas.

Este documento registra los hallazgos, análisis de riesgos, decisiones técnicas, acciones correctivas, resultados de verificación y recomendaciones de mantenimiento preventivo.

---

## 2. Alcance

La revisión de seguridad contempla los siguientes aspectos:

- Dependencias directas y transitivas del módulo API.
- Identificación de vulnerabilidades conocidas.
- Evaluación de alternativas de mitigación.
- Gestión de versiones de dependencias.
- Protección de variables de entorno.
- Manejo de datos y credenciales de prueba.
- Configuración de integración continua.
- Identificación de riesgos residuales.

La revisión no constituye una auditoría integral de seguridad ni una prueba de penetración.

---

## 3. Metodología

Para identificar y analizar posibles riesgos asociados a las dependencias JavaScript, se utilizaron los siguientes comandos.

### 3.1. Detección de vulnerabilidades

```bash
npm audit
```

Permite identificar vulnerabilidades conocidas asociadas a las dependencias directas y transitivas instaladas en el proyecto.

### 3.2. Simulación de correcciones

```bash
npm audit fix --dry-run
```

Permite evaluar las correcciones propuestas por npm sin aplicar modificaciones a las dependencias instaladas.

### 3.3. Consulta de actualizaciones

```bash
npm outdated
```

Permite identificar dependencias que cuentan con versiones más recientes.

### 3.4. Verificación de versiones instaladas

```bash
npm ls --depth=0
```

Permite consultar las dependencias directas del proyecto y sus versiones instaladas.

---

## 4. Hallazgo SEC-001 – Vulnerabilidades en dependencias de Newman

### 4.1. Información general

| Campo | Descripción |
|---|---|
| Identificador | SEC-001 |
| Fecha de detección | 07/12/2026 |
| Componente afectado | Automatización API REST |
| Herramienta | Newman |
| Versión | 6.2.3 |
| Método de detección | npm audit |
| Severidad máxima | Crítica |
| Estado inicial | En análisis |
| Estado final | Cerrado mediante sustitución de la dependencia |

### 4.2. Descripción del hallazgo

Durante la instalación y configuración inicial de Newman como herramienta de automatización API, se ejecutó una auditoría de seguridad mediante npm audit.

Se identificaron 19 vulnerabilidades asociadas al conjunto de dependencias instaladas.

### 4.3. Clasificación de vulnerabilidades

| Severidad | Cantidad |
|---|---:|
| Baja | 0 |
| Moderada | 6 |
| Alta | 12 |
| Crítica | 1 |
| **Total** | **19** |

### 4.4. Análisis del riesgo

La presencia de vulnerabilidades conocidas en las dependencias representa un riesgo potencial para la seguridad y mantenibilidad del proyecto.

Entre los posibles impactos se consideraron:

- Exposición a vulnerabilidades conocidas de terceros.
- Incorporación de dependencias potencialmente inseguras.
- Dificultades de mantenimiento.
- Incompatibilidades durante futuras actualizaciones.
- Riesgos asociados a la ejecución de scripts y herramientas en ambientes de integración continua.

La auditoría identificó vulnerabilidades conocidas, pero no se realizaron pruebas de explotación para determinar su aplicabilidad específica al proyecto.

### 4.5. Evaluación de la solución automática

La solución automática propuesta por npm requería cambiar Newman de la versión 6.2.3 a la versión 4.6.1.

Este cambio representaba una reducción de versión principal y podía introducir incompatibilidades funcionales.

Se ejecutaron los siguientes comandos para evaluar las alternativas disponibles:

```bash
npm audit fix --dry-run
npm outdated
```

No se identificaron correcciones compatibles mediante la simulación ni actualizaciones directas disponibles que permitieran resolver el hallazgo manteniendo la configuración evaluada.

### 4.6. Decisión técnica

Se decidió no ejecutar el comando:

```bash
npm audit fix --force
```

La aplicación de una corrección forzada sin evaluar previamente su impacto podía afectar la estabilidad, compatibilidad y reproducibilidad del proyecto.

En su lugar, se analizaron herramientas alternativas permitidas por los requisitos de la prueba técnica.

### 4.7. Medidas preventivas iniciales

Mientras se evaluaba una solución definitiva, se consideraron las siguientes medidas:

- Utilizar únicamente colecciones y scripts de confianza.
- No utilizar credenciales reales ni información sensible.
- Mantener habilitada la validación de certificados HTTPS.
- Evaluar actualizaciones compatibles.
- Registrar las versiones de las dependencias mediante package-lock.json.
- Evitar actualizaciones forzadas sin realizar pruebas de regresión.

Estas medidas preventivas no constituían una corrección definitiva de las vulnerabilidades identificadas.

---

## 5. Acción correctiva – Sustitución de Newman por Playwright

### 5.1. Alternativa seleccionada

Se decidió sustituir Newman por Playwright Test para implementar la automatización API REST.

Playwright permite realizar peticiones HTTP y validar respuestas sin necesidad de iniciar un navegador.

### 5.2. Criterios de selección

La herramienta fue seleccionada considerando los siguientes criterios:

| Criterio | Justificación |
|---|---|
| Compatibilidad | Herramienta permitida por la prueba técnica |
| Seguridad | Resultado favorable en la auditoría inicial |
| Automatización API | Soporte para peticiones HTTP |
| Validaciones | Aserciones sobre respuestas y códigos de estado |
| JSON Schema | Posibilidad de integración con AJV |
| Reportes | Generación de reportes HTML |
| Integración continua | Compatibilidad con GitHub Actions |
| Mantenibilidad | Separación de configuración, datos y escenarios |
| Reproducibilidad | Gestión de versiones mediante npm y package-lock.json |
| Licenciamiento | Herramienta de código abierto |

### 5.3. Implementación

Se incorporó Playwright Test en su versión 1.65.2.

Posteriormente, se agregó AJV como biblioteca de apoyo para la validación de estructuras JSON mediante JSON Schema.

La sustitución de Newman permitió mantener el alcance funcional de las pruebas API sin depender de la herramienta inicialmente evaluada.

---

## 6. Verificación de la acción correctiva

### 6.1. Auditoría inicial de Playwright

Después de instalar Playwright, se ejecutó nuevamente:

```bash
npm audit
```

Resultados obtenidos:

| Métrica | Resultado |
|---|---:|
| Paquetes auditados | 4 |
| Vulnerabilidades bajas | 0 |
| Vulnerabilidades moderadas | 0 |
| Vulnerabilidades altas | 0 |
| Vulnerabilidades críticas | 0 |
| **Total de vulnerabilidades** | **0** |

Esta auditoría se realizó antes de incorporar AJV.

### 6.2. Auditoría posterior a la instalación de AJV

**Fecha de verificación:** 07/12/2026.

Una vez incorporadas las dependencias necesarias para la automatización API, se realizó una nueva auditoría desde el directorio api.

Comando ejecutado:

```bash
npm audit
```

Resultado obtenido:

```text
found 0 vulnerabilities
```

Posteriormente, se verificaron las versiones exactas de las dependencias directas:

```bash
npm ls --depth=0
```

Resultado obtenido:

```text
api@1.0.0
+-- @playwright/test@1.65.2
`-- ajv@8.20.0
```

### 6.3. Dependencias finales del módulo API

| Dependencia | Versión instalada | Propósito |
|---|---|---|
| @playwright/test | 1.65.2 | Automatización de pruebas API REST |
| ajv | 8.20.0 | Validación de JSON Schema |

### 6.4. Comparación de resultados

| Severidad | Newman 6.2.3 | Playwright + AJV |
|---|---:|---:|
| Baja | 0 | 0 |
| Moderada | 6 | 0 |
| Alta | 12 | 0 |
| Crítica | 1 | 0 |
| **Total** | **19** | **0** |

La sustitución de Newman permitió eliminar del conjunto de dependencias utilizado las vulnerabilidades previamente reportadas por npm audit.

### 6.5. Estado final del hallazgo

| Campo | Resultado |
|---|---|
| Identificador | SEC-001 |
| Acción correctiva | Sustitución de Newman por Playwright |
| Dependencias finales | Playwright 1.65.2 y AJV 8.20.0 |
| Vulnerabilidades conocidas detectadas | 0 |
| Estado | Cerrado |
| Fecha de cierre | 07/12/2026 |
| Seguimiento | Auditorías periódicas |

El cierre corresponde a la eliminación de la dependencia afectada del módulo API, no a la corrección de las vulnerabilidades internas de Newman.

---

## 7. Gestión segura de dependencias

### 7.1. Dependencias JavaScript

Las dependencias del módulo API se administran mediante:

- package.json.
- package-lock.json.
- npm.

Se conserva el archivo package-lock.json dentro del repositorio para facilitar instalaciones reproducibles.

Para instalar las dependencias se recomienda utilizar:

```bash
npm ci
```

Este comando instala las versiones registradas en package-lock.json y evita modificaciones involuntarias en la resolución de dependencias durante la instalación.

### 7.2. Dependencias Java

Las dependencias de automatización móvil se administran mediante Apache Maven y el archivo pom.xml.

Se utilizan versiones explícitas para las principales bibliotecas del proyecto.

También se incorporó Selenium BOM dentro de dependencyManagement para mantener alineadas las versiones de los componentes de Selenium.

Para consultar las dependencias Java:

```bash
mvn dependency:tree
```

La alineación de versiones contribuye a la estabilidad y compatibilidad del proyecto.

Sin embargo, el análisis del árbol de dependencias no constituye por sí mismo una auditoría de vulnerabilidades de Java.

---

## 8. Protección de variables de entorno

El módulo API utiliza un archivo .env para almacenar la configuración del entorno.

Las variables utilizadas son:

```dotenv
BASE_URL=https://dummyjson.com
MAX_RESPONSE_TIME=1500
```

Aunque estas variables no contienen información confidencial, se mantiene una separación entre la configuración local y el código fuente.

### 8.1. Exclusión del control de versiones

El archivo .gitignore contiene las siguientes reglas:

```gitignore
.env
.env.*
!.env.example
```

Estas reglas permiten excluir los archivos de configuración local y conservar una plantilla pública de configuración.

### 8.2. Plantilla de configuración

El archivo .env.example se incluye en el repositorio para permitir que otros usuarios configuren su entorno sin depender de archivos locales del desarrollador.

### 8.3. Verificación

Se verificaron los archivos incluidos y excluidos del control de versiones mediante:

```bash
git status --short --ignored
```

Se confirmó que el archivo api/.env se encontraba excluido y que api/.env.example estaba incluido para su incorporación al repositorio.

---

## 9. Gestión de datos y credenciales de prueba

Los datos utilizados corresponden a aplicaciones y servicios públicos de demostración.

### Automatización móvil

Las credenciales utilizadas corresponden a usuarios de prueba de Sauce Labs My Demo App.

Se almacenan de manera centralizada en:

```text
src/test/resources/testdata/mobile-test-data.properties
```

Estas credenciales no corresponden a cuentas personales ni ambientes productivos.

### Automatización API

Los datos utilizados corresponden a productos ficticios del servicio DummyJSON.

Se almacenan en:

```text
api/testdata/products.data.json
```

No se utilizan tokens privados, credenciales empresariales ni información personal de clientes.

En caso de adaptar el proyecto a un ambiente productivo, las credenciales sensibles deberán administrarse mediante mecanismos seguros de gestión de secretos.

---

## 10. Seguridad en las comunicaciones

Las pruebas API utilizan el protocolo HTTPS para establecer comunicación con DummyJSON.

La configuración de Playwright mantiene habilitada la validación de certificados mediante:

```javascript
ignoreHTTPSErrors: false
```

Esta configuración evita ignorar automáticamente errores relacionados con certificados HTTPS.

La comunicación local entre las pruebas móviles y Appium se realiza mediante:

```text
http://127.0.0.1:4723
```

Esta dirección corresponde al entorno local de ejecución.

No se recomienda exponer Appium Server directamente a redes públicas sin aplicar controles adicionales de acceso y seguridad.

---

## 11. Seguridad en integración continua

Los workflows de GitHub Actions fueron configurados considerando las siguientes medidas:

### 11.1. Permisos mínimos

Los workflows incluyen:

```yaml
permissions:
  contents: read
```

Esta configuración limita los permisos del token de GitHub respecto al contenido del repositorio.

### 11.2. Instalación reproducible

El workflow API utiliza:

```bash
npm ci
```

Esto permite instalar las dependencias utilizando las versiones registradas en package-lock.json.

### 11.3. Control de versiones de herramientas

El workflow móvil especifica versiones de Appium y UiAutomator2.

También establece la versión del sistema Android y de la aplicación bajo prueba.

### 11.4. Descarga de la aplicación

El APK utilizado durante la automatización móvil se descarga desde el repositorio oficial de Sauce Labs My Demo App.

### 11.5. Gestión de reportes

Los reportes HTML y archivos de ejecución se configuran como artifacts de GitHub Actions.

El periodo de retención establecido es de 14 días.

### 11.6. Consideraciones adicionales

Los workflows utilizan acciones externas referenciadas mediante etiquetas de versión.

Como medida adicional de seguridad para futuros ambientes productivos, se recomienda evaluar la fijación de estas acciones mediante identificadores completos de commit SHA.

También se recomienda revisar periódicamente las versiones y procedencia de las acciones utilizadas.

La configuración de los workflows está implementada. Su ejecución efectiva deberá verificarse una vez publicado el repositorio.

---

## 12. Riesgos residuales y limitaciones

Aunque la auditoría actual del módulo API reportó cero vulnerabilidades conocidas, permanecen las siguientes consideraciones:

| Riesgo residual | Consideración |
|---|---|
| Nuevas vulnerabilidades | Pueden identificarse después de la fecha de auditoría |
| Dependencias Java | No se realizó una auditoría especializada de vulnerabilidades Maven |
| Herramientas globales | Appium y otras herramientas globales no forman parte de la auditoría npm local |
| Servicios externos | DummyJSON depende de infraestructura externa |
| Acciones de terceros | Los workflows utilizan componentes externos |
| Integridad del APK | No se implementó una verificación independiente mediante checksum |
| Entorno local | La seguridad depende también de la configuración del sistema operativo |

La ausencia de vulnerabilidades reportadas por npm audit no garantiza la ausencia absoluta de riesgos de seguridad.

Los resultados corresponden a las dependencias y a la información disponible en el momento de realizar la auditoría.

---

## 13. Recomendaciones de mantenimiento preventivo

Para mantener la seguridad y estabilidad del proyecto, se recomienda:

1. Ejecutar auditorías periódicas mediante npm audit.
2. Revisar actualizaciones disponibles mediante npm outdated.
3. Evaluar el impacto de las actualizaciones antes de aplicarlas.
4. Evitar correcciones forzadas sin análisis previo.
5. Mantener actualizado package-lock.json cuando se realicen cambios autorizados.
6. Ejecutar pruebas de regresión después de modificar dependencias.
7. Revisar periódicamente las dependencias Java.
8. Evaluar herramientas especializadas de análisis de vulnerabilidades para Maven.
9. Mantener excluidos los archivos que contengan información sensible.
10. Utilizar mecanismos seguros de gestión de secretos en ambientes productivos.
11. Revisar los permisos y versiones de las acciones utilizadas en GitHub Actions.
12. Documentar nuevos hallazgos y acciones correctivas.
13. Verificar la integridad de los archivos externos descargados cuando existan mecanismos oficiales disponibles.

---

## 14. Conclusión

Durante el desarrollo del proyecto se identificaron 19 vulnerabilidades conocidas asociadas al conjunto de dependencias instalado inicialmente con Newman 6.2.3, incluyendo una vulnerabilidad de severidad crítica.

Después de analizar las alternativas de corrección y sus posibles impactos, se decidió sustituir Newman por Playwright Test.

La decisión permitió mantener el alcance funcional de las pruebas API y evitar las dependencias afectadas identificadas durante la auditoría inicial.

Posteriormente, se incorporó AJV para la validación de JSON Schema y se realizó una nueva auditoría sobre las dependencias finales del módulo API.

El resultado obtenido fue de cero vulnerabilidades conocidas detectadas.

El hallazgo SEC-001 se considera cerrado mediante la sustitución de la herramienta afectada.

Se recomienda mantener un proceso de revisión periódica de dependencias, considerando que la seguridad es una actividad continua y que pueden identificarse nuevas vulnerabilidades después de la fecha de evaluación.
