# FirstAction

FirstAction es una aplicación móvil para gestionar el armario personal y descubrir combinaciones de ropa. El proyecto se desarrolla como trabajo intermodular del ciclo formativo de **Desarrollo de Aplicaciones Multiplataforma (DAM)**.

La aplicación permite organizar las prendas por características como nombre, color, marca, material, temporada y estilo, y muestra recomendaciones visuales para preparar el vestuario del día según la información disponible.

## Índice

- [Descripción](#descripción)
- [Estado actual del proyecto](#estado-actual-del-proyecto)
- [Objetivos](#objetivos)
- [Funcionalidades](#funcionalidades)
- [Tecnologías](#tecnologías)
- [Arquitectura](#arquitectura)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Base de datos](#base-de-datos)
- [Requisitos](#requisitos)
- [Instalación y ejecución](#instalación-y-ejecución)
- [Pruebas](#pruebas)
- [Diseño y recursos](#diseño-y-recursos)
- [Hoja de ruta](#hoja-de-ruta)
- [Autor](#autor)
- [Licencia](#licencia)

## Descripción

FirstAction nace con la intención de resolver dos necesidades relacionadas:

- Tener un registro digital de las prendas que forman el armario.
- Ayudar al usuario a elegir prendas y combinarlas con mayor facilidad.

El proyecto combina una interfaz creada con Jetpack Compose con repositorios locales que, en esta etapa inicial, proporcionan datos de ejemplo para construir y validar las pantallas.

## Estado actual del proyecto

El repositorio contiene una primera implementación funcional de la interfaz Android:

- Pantalla principal con saludo personalizado.
- Tarjeta de información meteorológica con datos mostrados de ejemplo.
- Tarjeta de look diario.
- Tarjeta reutilizable para mostrar cada prenda.
- Pantalla de armario basada en una cuadrícula.
- Filtros visuales en la pantalla del armario.
- Modelos iniciales de usuario y prenda.
- Repositorios locales con datos de prueba.
- Tema visual propio y recursos gráficos.

La interfaz todavía utiliza datos locales y no está conectada a una base de datos persistente, un servicio meteorológico ni un sistema de autenticación.

## Objetivos

El objetivo general es crear una aplicación sencilla e intuitiva para organizar el armario y generar recomendaciones de vestuario.

Los objetivos específicos son:

- Facilitar la consulta de las prendas disponibles.
- Clasificar las prendas por atributos relevantes.
- Mostrar combinaciones adaptadas a la temporada y al estilo.
- Incorporar información meteorológica en las recomendaciones.
- Permitir almacenar conjuntos y valorarlos o reutilizarlos.
- Proporcionar una gestión básica de perfiles y preferencias.

## Funcionalidades

### Implementadas

- Visualización del usuario de ejemplo.
- Visualización de una colección de prendas.
- Representación del look de un día.
- Vista de las prendas en formato de cuadrícula.
- Componentes visuales para tiempo, outfit y prendas.
- Uso de imágenes remotas mediante Coil.
- Tema claro con Jetpack Compose.
- Previsualizaciones de componentes y pantallas.

### Previstas

- Alta, edición y eliminación de prendas.
- Autenticación y registro de usuarios.
- Persistencia con Room o una base de datos remota.
- Integración de una API meteorológica.
- Recomendaciones reales a partir de temperatura y estación.
- Creación y gestión de conjuntos.
- Perfil, preferencias y cierre de sesión.
- Administración de usuarios y datos.

## Tecnologías

### Aplicación móvil

- Kotlin
- Jetpack Compose
- Material 3
- Android SDK
- Navigation 3
- Kotlin Serialization
- Lifecycle y ViewModel Compose
- Coil para carga de imágenes

### Herramientas y diseño

- Android Studio
- Gradle
- Figma

### Persistencia y servicios previstos

- Room o persistencia remota para los datos de usuario y prendas.
- API meteorológica para consultar ubicación, temperatura y condiciones.
- Diseño inicial documentado para una base de datos MySQL.

## Arquitectura

La estructura actual sigue una separación básica por responsabilidades:

- `model`: clases de datos del dominio.
- `data`: repositorios con datos de ejemplo.
- `ui/screens`: pantallas principales.
- `ui/components`: componentes reutilizables.
- `ui/theme`: colores, tipografías y tema de Material 3.

La aplicación puede evolucionar hacia una arquitectura con capas de datos, dominio y presentación, incluyendo:

1. Interfaces de repositorio.
2. Implementaciones locales o remotas.
3. ViewModels para gestionar el estado de las pantallas.
4. Casos de uso para las reglas de recomendación.
5. Fuente única de datos persistida.

## Estructura del proyecto

```text
FirstAction/
├── README.md
├── BD/
│   ├── README.md
│   ├── diagrama.png
│   └── tablas.png
└── JetPackCompose/
    ├── app/
    │   └── src/main/
    │       ├── java/net/iesseveroochoa/carlesmorajavaloyes/jetpackcompose/
    │       │   ├── data/
    │       │   │   ├── ClotheRepository.kt
    │       │   │   └── UserRepository.kt
    │       │   ├── model/
    │       │   ├── ui/
    │       │   │   ├── components/
    │       │   │   ├── screens/
    │       │   │   └── theme/
    │       │   ├── FirstActionApp.kt
    │       │   └── MainActivity.kt
    │       └── res/
    ├── build.gradle.kts
    ├── settings.gradle.kts
    └── gradle/libs.versions.toml
```

## Base de datos

El diseño inicial contempla las siguientes entidades:

### Usuario

`id`, `nombre`, `correo`, `contraseña_hash`, `fotoPerfil`, `ciudad`, `rol` y `edad`.

### Prenda

`id`, `usuario_id`, `nombre`, `foto_url`, `categoria`, `parte`, `color`, `marca`, `material`, `estilo`, `estacion`, `temp_min`, `temp_max`, `impermeable`, `estado` y `descripcion`.

### Conjunto

`id`, `usuario_id`, `fecha`, `descripcion`, `meteorologia_id` y `ocasion`.

### Meteorología

`id`, `ubicacion`, `fecha_hora`, `temperatura`, `condicion`, `sensacion_termica`, `humedad`, `momento`, `probabilidad_lluvia` y `viento`.

El diagrama y las tablas trabajadas se encuentran en la carpeta [BD](./BD).

![Diagrama de base de datos](./BD/diagrama.png)

![Diseño de tablas](./BD/tablas.png)

Para consultar la información y decisiones de modelado, visita [BD/README.md](./BD/README.md).

## Requisitos

Para trabajar con el proyecto se recomienda:

- Android Studio actualizado.
- JDK compatible con el proyecto.
- SDK de Android API 37.
- Dispositivo Android o emulador con API 26 como mínimo.
- Conexión a Internet para descargar dependencias y cargar las imágenes remotas de ejemplo.

La aplicación está configurada con:

- `minSdk`: 26
- `targetSdk`: 37
- `compileSdk`: 37
- `versionCode`: 1
- `versionName`: 1.0
- Java/Kotlin configurado para Java 11

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/Carlesrock/FirstAction.git
cd FirstAction
```

### 2. Abrir el proyecto

Abre Android Studio y selecciona la carpeta `JetPackCompose`.

### 3. Sincronizar Gradle

Android Studio descargará automáticamente las dependencias declaradas en Gradle. También puede hacerse desde la terminal:

```bash
cd JetPackCompose
gradlew.bat build
```

En sistemas Unix, utiliza:

```bash
./gradlew build
```

### 4. Ejecutar la aplicación

Selecciona un emulador o dispositivo físico y pulsa **Run** en Android Studio.

## Pruebas

El módulo incluye pruebas unitarias e instrumentadas de ejemplo:

- Pruebas unitarias en `app/src/test`.
- Pruebas de instrumentación en `app/src/androidTest`.

Para ejecutar las pruebas unitarias:

```bash
cd JetPackCompose
gradlew.bat test
```

Las pruebas y flujos actuales deberían ampliarse para validar repositorios, componentes Compose y reglas de recomendación a medida que se implemente la lógica de negocio.

## Diseño y recursos

La aplicación incluye iconos propios, ilustraciones vectoriales y recursos de launcher dentro de `app/src/main/res`.

- Vectoriales: `drawable`
- Icono de aplicación: `mipmap`
- Textos localizables: `values/strings.xml`
- Colores y tema: `values/colors.xml` y `values/themes.xml`

Los modelos visuales y diseños previos del proyecto se están desarrollando con Figma.

## Hoja de ruta

- Conectar los repositorios con Room.
- Añadir operaciones CRUD para prendas.
- Implementar navegación entre inicio, armario y perfil.
- Incorporar registro e inicio de sesión.
- Añadir la integración con una API meteorológica.
- Crear el motor de recomendaciones por temperatura, estación, ocasión y estilo.
- Permitir guardar, editar y reutilizar conjuntos.
- Añadir estados vacíos, carga y error.
- Ampliar las pruebas unitarias y de interfaz.

## Autor

Proyecto desarrollado por **Carles Mora Javaloyes**.

## Licencia

Licencia pendiente de definir.
