# Programación Asíncrona en Android - M5_AE4

Aplicación Android (Kotlin) que simula una descarga en segundo plano usando `Thread` + `Handler`, sin bloquear la interfaz de usuario.

## Objetivo del ejercicio

Implementar una app que cumpla el enunciado del PDF:

- Botón `Start Download`.
- `ProgressBar` horizontal.
- `TextView` con progreso: `Descargando: X%`.
- `TextView` final con mensaje: `¡Descarga completada!`.
- Lógica asíncrona con `Thread`.
- Actualización segura de UI con `Handler` en el hilo principal.
- Bloqueo del botón durante la descarga para evitar múltiples inicios.

## Implementación realizada

Se creó una actividad principal en Kotlin (`MainActivity`) con:

- Inicio de descarga al presionar botón.
- Simulación de progreso de `0` a `100` en pasos de `10` cada `1` segundo.
- Envío de mensajes al hilo principal mediante `Handler(Looper.getMainLooper())`.
- Actualización de:
  - `ProgressBar`.
  - `TextView` de porcentaje.
  - `TextView` de éxito al completar.
- Logs con tag `AsyncDownloadApp` para verificar ejecución en `logcat`.
- Limpieza en ciclo de vida (`onDestroy`) para evitar fugas/interrupciones no controladas.

## Estructura principal

- `app/src/main/java/com/talento/programacinasncronaenandroid/MainActivity.kt`
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/values/strings.xml`
- `app/src/main/AndroidManifest.xml`

## Requisitos técnicos

- Android Studio / SDK Android instalado.
- Java 11 para compilación.
- Gradle Wrapper incluido en el proyecto.

## Compilación

Desde la raíz del proyecto:

```powershell
.\gradlew.bat assembleDebug
```