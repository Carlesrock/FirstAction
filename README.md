# First Action

First Action es un proyecto de aplicación Android para organizar un armario digital y mostrar combinaciones de ropa. El repositorio reúne el prototipo móvil en Kotlin y Jetpack Compose y el esquema MySQL previsto para almacenar usuarios, prendas y conjuntos.

> **Estado del proyecto:** prototipo en desarrollo. La interfaz móvil usa datos de ejemplo definidos en repositorios Kotlin; todavía no está conectada a MySQL ni a un servicio meteorológico. Algunas pantallas y botones son visuales y aún no ejecutan acciones.

## Funcionalidad disponible

- Pantalla principal con saludo, tarjeta de tiempo de ejemplo y vista de un conjunto.
- Vista de armario con prendas de ejemplo en una cuadrícula.
- Componentes y pantallas iniciales para el flujo de alta de prendas.
- Modelos de usuario y prenda, y repositorios locales en memoria para los datos de demostración.
- Esquema MySQL con usuarios, colores, rangos de temperatura, prendas, usos, conjuntos y sus relaciones.

El proyecto no incluye todavía autenticación, persistencia local o remota desde Android, consulta real del tiempo, ni un flujo funcional completo para crear, editar o borrar prendas.

## Tecnologías

- Kotlin y Jetpack Compose con Material 3.
- Android Gradle Plugin 9.5.3 y Gradle Wrapper 9.6.0.
- Kotlin 2.5.0.
- Android: `minSdk 26`, `compileSdk 37` y `targetSdk 37`.
- Coil 3 para cargar imágenes remotas en la interfaz.
- MySQL 8.0.16 o posterior para el esquema descrito en `database/`.

El wrapper está configurado para usar un toolchain de JDK 25 para Gradle. Si el JDK no está instalado, Gradle puede descargarlo mediante la configuración de toolchains del proyecto; para ello se necesita acceso a la red. Android Studio también debe tener instalado el SDK de Android 37.

## Estructura

```text
.
├── database/
│   ├── first_action.sql       # Creación del esquema y datos iniciales de ejemplo
│   ├── README.md              # Documentación del modelo de datos
│   └── scheme/                # Diagramas de tablas y relaciones
└── mobile/
    ├── app/
    │   └── src/
    │       ├── main/          # Aplicación Android, recursos y código Kotlin
    │       ├── test/          # Pruebas unitarias
    │       └── androidTest/   # Pruebas instrumentadas
    ├── gradle/                # Wrapper y catálogo de versiones
    └── build.gradle.kts       # Configuración Gradle del proyecto Android
```

El código Kotlin está bajo el paquete `net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose`. Dentro de `app/src/main/java/` se organiza principalmente en:

- `ui/screens`: pantallas principales, armario, perfil y alta de prendas.
- `ui/components`: tarjetas y controles reutilizables.
- `ui/theme`: colores, tipografía y tema de Compose.
- `model`: modelos de usuario y prenda, estilos y estaciones.
- `data`: repositorios de demostración en memoria.

## Requisitos

- Android Studio compatible con Android Gradle Plugin 9.5.3.
- SDK de Android 37 y herramientas de compilación correspondientes.
- JDK 25 para el daemon de Gradle, instalado o descargable por Gradle.
- Windows, macOS o Linux. Se incluyen scripts del wrapper para Unix (`gradlew`) y Windows (`gradlew.bat`).

## Abrir y ejecutar la app

1. Clona o descarga este repositorio.
2. Abre la carpeta `mobile/` en Android Studio.
3. Espera a que termine la sincronización de Gradle e instala los componentes de Android SDK que solicite el IDE.
4. Selecciona la configuración `app` y un emulador o dispositivo Android con API 26 o posterior.
5. Ejecuta la aplicación desde Android Studio.

También puedes compilar desde la terminal, situado en `mobile/`:

```bash
# Linux o macOS
./gradlew assembleDebug

# Windows PowerShell
.\gradlew.bat assembleDebug
```

El APK de depuración se genera en `mobile/app/build/outputs/apk/debug/`.

## Base de datos

El esquema y sus instrucciones de uso están documentados en [`database/README.md`](database/README.md). Para crear la base de datos y cargar los datos SQL de ejemplo:

```bash
mysql -u <usuario> -p < database/first_action.sql
```

**El script elimina la base de datos `first_action` si ya existe y la vuelve a crear.** No lo ejecutes si necesitas conservar datos existentes. Las credenciales de ejemplo incluidas en SQL no son credenciales reales.

La aplicación Android no usa aún esta base de datos. No hay servidor ni API incluidos en el repositorio para conectar el móvil a MySQL.

## Pruebas

Hay módulos de pruebas unitarias e instrumentadas de ejemplo en `mobile/app/src/test/` y `mobile/app/src/androidTest/`. Para ejecutarlas desde `mobile/`:

```bash
./gradlew test
./gradlew connectedAndroidTest
```

En Windows se puede usar `.\gradlew.bat` en lugar de `./gradlew`. Las pruebas instrumentadas requieren un emulador o dispositivo Android conectado.

## Diagramas

Los diagramas del modelo de datos están en [`database/scheme/`](database/scheme/). Consulta [`database/README.md`](database/README.md) para el detalle de tablas y relaciones.

## Autor

Carles Mora Javaloyes — proyecto intermodular del ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM).
