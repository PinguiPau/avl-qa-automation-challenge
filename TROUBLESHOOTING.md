# Troubleshooting - Diagnóstico y resolución de incidentes

## 1. Objetivo

Este documento registra los incidentes técnicos identificados durante
la ejecución de las pruebas automatizadas en GitHub Actions, las
evidencias recolectadas, el proceso de diagnóstico, las medidas de
mitigación implementadas y los resultados obtenidos.

---

## 2. Registro del incidente

| Campo | Descripción |
|---|---|
| Identificador | INC-001 |
| Fecha | 08/12/2026 |
| Título | Fallo intermitente de automatización móvil por ANR de Pixel Launcher |
| Entorno | GitHub Actions - Ubuntu |
| Sistema operativo móvil | Android 14 - API 34 |
| Imagen inicial | Google APIs |
| Herramienta | Appium y UiAutomator2 |
| Severidad | Alta |
| Prioridad | Alta |
| Clasificación | Incidente de infraestructura y entorno de pruebas |
| Estado | Mitigado y validado |

### 2.1. Descripción del problema

Durante las ejecuciones de las pruebas móviles en GitHub Actions,
se identificó un comportamiento intermitente en el cual los
escenarios automatizados finalizaban con errores de tipo
TimeoutException.

Las mismas pruebas se ejecutaban correctamente en el entorno local
y en determinadas ejecuciones de integración continua.

El incidente volvió a presentarse en la ejecución número 5,
activada después de publicar una actualización del archivo README.md,
sin haber realizado modificaciones en el código de automatización.

### 2.2. Comportamiento esperado

- El emulador Android debe iniciar correctamente.
- Appium debe establecer una sesión con la aplicación.
- La aplicación debe mostrar el catálogo de productos.
- Los elementos deben estar disponibles para su interacción.
- Los cinco escenarios móviles deben ejecutarse correctamente.
- El workflow debe finalizar exitosamente.

### 2.3. Comportamiento observado

- El emulador inició correctamente.
- Appium estableció las sesiones de automatización.
- Las pruebas no pudieron interactuar con los elementos esperados.
- Las esperas explícitas alcanzaron su límite de 10 segundos.
- Los cinco escenarios finalizaron con errores.
- Maven reportó BUILD FAILURE.

---

## 3. Impacto del incidente

El incidente afectó la totalidad de los escenarios funcionales
móviles ejecutados en GitHub Actions.

| Caso de prueba | Escenario | Resultado |
|---|---|---|
| MOB-001 | Inicio de sesión exitoso | Error |
| MOB-002 | Inicio de sesión con usuario bloqueado | Error |
| MOB-003 | Validación de usuario obligatorio | Error |
| MOB-004 | Navegación al detalle de un producto | Error |
| MOB-005 | Modificación de cantidades del carrito | Error |

Resumen de la ejecución afectada:

| Métrica | Resultado |
|---|---:|
| Pruebas ejecutadas | 5 |
| Pruebas exitosas | 0 |
| Fallos de aserción | 0 |
| Errores de ejecución | 5 |
| Pruebas omitidas | 0 |

La automatización API no presentó errores asociados a este incidente.

---

## 4. Análisis inicial

### 4.1. Errores identificados

Los registros de ejecución mostraron excepciones relacionadas
con las condiciones de espera de Selenium.

```text
org.openqa.selenium.TimeoutException
```

Los elementos afectados fueron:

| Elemento | Estrategia de localización |
|---|---|
| View menu | Accessibility ID |
| productTV | Resource ID |
| Sauce Labs Backpack | XPath relativo |

Los errores se presentaron durante las primeras interacciones
de cada escenario.

### 4.2. Hipótesis iniciales

| Hipótesis | Resultado del análisis |
|---|---|
| Error de conexión con Appium | Descartado como causa inmediata |
| Emulador no disponible | Descartado como causa inmediata |
| Aplicación no instalada | Descartado |
| Localizadores incorrectos | No respaldado por las evidencias |
| Tiempo de espera insuficiente | No identificado como causa inmediata |
| Aplicación bloqueada en pantalla de carga | Descartado |
| Ventana emergente del sistema operativo | Confirmado |

Se decidió investigar las evidencias antes de modificar los
localizadores, incrementar los tiempos de espera o incorporar
reintentos automáticos.

---

## 5. Recolección de evidencias

Como resultado de un incidente anterior, se había implementado
un mecanismo de diagnóstico dentro de la clase BasePage.java.

Este mecanismo permite generar evidencias cuando una condición
de espera explícita alcanza su tiempo máximo.

### 5.1. Evidencias disponibles

| Evidencia | Formato | Propósito |
|---|---|---|
| Captura de pantalla | PNG | Identificar el estado visual del dispositivo |
| Jerarquía de elementos | XML | Analizar los elementos disponibles |
| Contexto de ejecución | TXT | Identificar localizador, paquete y actividad |
| Registros de Appium | LOG | Analizar las sesiones y comandos |
| Reportes de Surefire | XML y HTML | Consultar los resultados de las pruebas |

Las evidencias se generan en:

```text
target/evidence/
```

Los resultados de Maven se encuentran en:

```text
target/surefire-reports/
```

Estos archivos se almacenan como artefactos de GitHub Actions,
permitiendo su análisis incluso después de finalizar el emulador.

---

## 6. Diagnóstico del incidente

### 6.1. Evidencia visual

Durante la revisión de las cinco capturas de pantalla se
identificó una ventana emergente del sistema operativo con
el siguiente mensaje:

```text
Pixel Launcher isn't responding

Close app
Wait
```

La ventana correspondía a un ANR (Application Not Responding)
del componente Pixel Launcher.

El catálogo de Sauce Labs My Demo App se encontraba cargado,
pero la ventana emergente estaba superpuesta sobre la aplicación.

### 6.2. Evidencia XML

La jerarquía de elementos permitió identificar los siguientes
componentes de la ventana emergente:

```xml
text="Pixel Launcher isn't responding"
resource-id="android:id/alertTitle"
```

```xml
text="Close app"
resource-id="android:id/aerr_close"
```

```xml
text="Wait"
resource-id="android:id/aerr_wait"
```

Estos elementos pertenecen al sistema operativo Android y no
a la aplicación bajo prueba.

### 6.3. Evidencia del contexto de ejecución

Los archivos TXT generados durante los errores confirmaron
que la aplicación se encontraba en la actividad esperada.

```text
Paquete: com.saucelabs.mydemoapp.android
Actividad: .view.activities.MainActivity
```

### 6.4. Causa inmediata identificada

La causa inmediata del incidente fue la aparición de una
ventana emergente ANR de Pixel Launcher, que bloqueaba las
interacciones de Appium con la aplicación bajo prueba.

La ventana impedía que los elementos esperados estuvieran
disponibles para las condiciones de espera explícita.

No se identificó un defecto funcional de Sauce Labs My Demo App
como origen de este incidente.

La causa raíz del bloqueo interno de Pixel Launcher no pudo
determinarse de manera concluyente.

---

## 7. Estrategia de mitigación

Se decidió intervenir el entorno de ejecución en lugar de
modificar los escenarios automatizados.

La aplicación bajo prueba no requiere servicios adicionales
de Google para ejecutar las funcionalidades seleccionadas.

Por esta razón, se implementó una imagen Android AOSP
(Android Open Source Project) como alternativa a la imagen
Google APIs utilizada inicialmente.

### 7.1. Cambios implementados

| Configuración | Antes | Después |
|---|---|---|
| Imagen Android | google_apis | default (AOSP) |
| Nivel de API | 34 | 34 |
| Arquitectura | x86_64 | x86_64 |
| Perfil | Pixel 6 | Pixel 6 |
| Arranque limpio explícito | No | Sí |
| Verificación adicional de arranque | No | Sí |
| Evento de desbloqueo | No explícito | Sí |
| Registros Android Logcat | No | Sí |
| Esperas explícitas | 10 segundos | 10 segundos |
| Reintentos automáticos | No | No |

Los cambios se realizaron en:

```text
.github/workflows/mobile-tests.yml
```

### 7.2. Cambio de imagen Android

```yaml
api-level: 34
target: default
arch: x86_64
profile: pixel_6
```

Se mantuvieron la versión de Android, la arquitectura y el
perfil del dispositivo para reducir las diferencias entre
los entornos de ejecución.

### 7.3. Configuración del arranque del emulador

```yaml
emulator-options: -no-window -gpu swiftshader_indirect -no-snapshot -noaudio -no-boot-anim -wipe-data
```

| Parámetro | Propósito |
|---|---|
| -no-window | Ejecutar el emulador sin ventana gráfica |
| -gpu swiftshader_indirect | Utilizar renderizado gráfico por software |
| -no-snapshot | Evitar reutilizar estados anteriores |
| -noaudio | Deshabilitar el audio |
| -no-boot-anim | Deshabilitar la animación de inicio |
| -wipe-data | Restablecer los datos del dispositivo |

### 7.4. Verificación del arranque

```bash
timeout 120 bash -c 'until [ "$(adb shell getprop sys.boot_completed | tr -d "\r")" = "1" ]; do sleep 2; done'
```

Este comando verifica que Android haya completado su proceso
de arranque antes de continuar con la ejecución.

Se establece un límite máximo de 120 segundos, evitando
esperas indefinidas.

### 7.5. Desbloqueo del dispositivo

```bash
adb shell input keyevent 82
```

Este comando envía un evento de teclado que permite descartar
la pantalla de bloqueo en dispositivos sin bloqueo seguro.

### 7.6. Captura de registros Android

```bash
adb logcat -v threadtime > android-logcat.log 2>&1 &
```

Se incorporó Logcat para almacenar los registros generados
por Android durante la ejecución.

Esta información permite investigar futuros incidentes
relacionados con:

- Application Not Responding (ANR).
- Excepciones del sistema operativo.
- Cierres inesperados de aplicaciones.
- Problemas de inicialización.
- Errores relacionados con componentes de Android.

El archivo se incorpora al artefacto mobile-test-report.

### 7.7. Control de versiones

Los cambios fueron publicados mediante el siguiente commit:

```text
6eadc9e
fix: mitigate emulator ANR using AOSP and improve Android diagnostics
```

---

## 8. Validación de la mitigación

Para evaluar la estabilidad del nuevo entorno se realizaron
tres ejecuciones consecutivas, sin modificaciones adicionales
en el código de automatización.

### 8.1. Resultados de integración continua

| Ejecución | Imagen Android | Activación | Resultado | Duración |
|---|---|---|---|---|
| #4 | Google APIs | Push | Exitosa | 4 min 12 s |
| #5 | Google APIs | Push | Fallida | 4 min 09 s |
| #6 | AOSP | Push | Exitosa | 2 min 54 s |
| #7 | AOSP | Manual | Exitosa | 2 min 43 s |
| #8 | AOSP | Manual | Exitosa | 2 min 43 s |

### 8.2. Resumen de las ejecuciones con AOSP

| Métrica | Resultado |
|---|---:|
| Ejecuciones realizadas | 3 |
| Ejecuciones exitosas | 3 |
| Ejecuciones fallidas | 0 |
| Porcentaje de éxito observado | 100% |
| Tiempo promedio | 2 min 46.67 s |
| Menor tiempo registrado | 2 min 43 s |
| Mayor tiempo registrado | 2 min 54 s |

### 8.3. Comparación de tiempos

La ejecución exitosa número 4, utilizando Google APIs,
registró una duración de 252 segundos.

Las tres ejecuciones realizadas con AOSP registraron
un promedio de 166.67 segundos.

```text
Reducción porcentual:

((252 - 166.67) / 252) * 100

Resultado aproximado: 33.9%
```

Se observó una reducción aproximada del 33.9% en la duración
promedio del workflow móvil frente a la ejecución exitosa
utilizada como referencia.

Este resultado corresponde a las ejecuciones observadas y
no constituye una prueba controlada de rendimiento.

---

## 9. Verificación de evidencias posteriores

Se realizó una revisión detallada del artefacto correspondiente
a la ejecución móvil número 8.

### 9.1. Resultados de Surefire

| Métrica | Resultado |
|---|---:|
| Pruebas ejecutadas | 5 |
| Pruebas exitosas | 5 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Porcentaje de éxito | 100% |

### 9.2. Análisis de Android Logcat

El archivo android-logcat.log contiene aproximadamente
3.76 MB de registros del sistema operativo.

Se realizaron búsquedas de indicadores relacionados con
el incidente original.

| Indicador | Coincidencias |
|---|---:|
| ANR in | 0 |
| am_anr | 0 |
| isn't responding | 0 |
| FATAL EXCEPTION | 0 |
| Pixel Launcher | 0 |

No se identificaron coincidencias de estos indicadores en
los registros disponibles de la ejecución número 8.

### 9.3. Evidencias de diagnóstico

No se generaron nuevas capturas de diagnóstico por errores
de tiempo de espera durante la ejecución exitosa.

Este comportamiento es consistente con el funcionamiento
esperado del mecanismo implementado en BasePage.java.

### 9.4. Integridad de los escenarios

Durante la implementación de la mitigación no se realizaron
modificaciones en:

- Los casos de prueba funcionales.
- Los localizadores.
- Los datos de prueba.
- Las aserciones.
- Los tiempos de espera explícita.
- La lógica de validación.
- La arquitectura Page Object Model.

Tampoco se incorporaron reintentos automáticos para ocultar
posibles errores de ejecución.

---

## 10. Criterios de cierre

| Criterio | Estado |
|---|---|
| Identificar la causa inmediata del incidente | Cumplido |
| Recolectar evidencias del fallo | Cumplido |
| Implementar una medida de mitigación | Cumplido |
| Mantener la integridad de los escenarios | Cumplido |
| Obtener tres ejecuciones consecutivas exitosas | Cumplido |
| Verificar los resultados de Surefire | Cumplido |
| Revisar los registros Android de la última ejecución | Cumplido |
| Documentar el proceso de diagnóstico | Cumplido |

**Estado final: incidente mitigado y validado para el alcance
de la prueba técnica.**

---

## 11. Limitaciones del análisis

- No se determinó de manera concluyente la causa interna
  del ANR de Pixel Launcher.
- Tres ejecuciones exitosas no garantizan la ausencia de
  futuros incidentes del entorno.
- La revisión detallada de Logcat corresponde a la ejecución
  número 8.
- La reducción de tiempos puede estar influenciada por
  diferentes condiciones de infraestructura.
- Se implementaron varios cambios simultáneamente, por lo
  que no es posible atribuir toda la mejora exclusivamente
  al cambio de imagen Android.
- La validación corresponde al alcance de los cinco escenarios
  funcionales móviles implementados.

---

## 12. Lecciones aprendidas

Durante la investigación y mitigación del incidente se
identificaron los siguientes aprendizajes:

- Un fallo de automatización no necesariamente representa
  un defecto funcional de la aplicación bajo prueba.
- Los componentes del entorno pueden afectar la estabilidad
  de las pruebas automatizadas.
- Las capturas de pantalla y jerarquías XML facilitan el
  diagnóstico de errores remotos.
- Los registros del sistema operativo complementan la
  información proporcionada por Appium.
- Incrementar tiempos de espera sin investigar la causa
  puede ocultar problemas del entorno.
- Los reintentos automáticos no deben utilizarse como
  sustituto del análisis de incidentes.
- Las ejecuciones consecutivas permiten obtener mayor
  confianza en una medida de mitigación.
- La documentación de incidentes facilita el mantenimiento
  y la resolución de problemas futuros.

---

## 13. Conclusión

La implementación de mecanismos de diagnóstico permitió
identificar que los errores intermitentes de automatización
móvil estaban asociados a una ventana emergente ANR de
Pixel Launcher dentro del entorno de integración continua.

Como medida de mitigación se modificó la configuración del
emulador, utilizando una imagen AOSP, incorporando verificaciones
adicionales de inicialización y habilitando la captura de
registros del sistema operativo.

Posteriormente se obtuvieron tres ejecuciones consecutivas
exitosas y se verificaron los resultados de las pruebas y
los registros de Android de la última ejecución.

La solución permitió mejorar la estabilidad observada del
entorno sin modificar los escenarios funcionales ni incorporar
mecanismos que ocultaran los errores.

Este proceso evidencia la importancia del análisis de
evidencias, la observabilidad, la investigación de incidentes
y la validación de soluciones dentro de un proyecto de
automatización de pruebas.

---

## 14. Referencias

- [Repositorio del proyecto](https://github.com/PinguiPau/avl-qa-automation-challenge)
- [Historial de GitHub Actions](https://github.com/PinguiPau/avl-qa-automation-challenge/actions)
- [Android Open Source Project](https://source.android.com/)
- [Android ANR](https://developer.android.com/topic/performance/vitals/anr)
- [Android Logcat](https://developer.android.com/tools/logcat)
- [Android Emulator Runner](https://github.com/ReactiveCircus/android-emulator-runner)
- [Appium](https://appium.io/docs/en/latest/)

---

## 15. Autor

**Paula Sepúlveda**

Estudiante de Ingeniería de Software | Analista QA Junior

Proyecto desarrollado como parte de la prueba técnica para
Ingeniero QA Automatización Junior de AVL Mobility Solutions.