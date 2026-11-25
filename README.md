# FirstAction

First Action ha sido creado con la idea de poder presentar una aplicación móvil para mi proyecto intermodular de curso 
que estoy realizando que és FP Desarrollo de Aplicaciones Multiplataforma(DAM)



## Índice 
1. [Descripción](#descripción)
2. [Objetivos](#objetivos)
3. [Tecnologías ](#tecnologías)
4. [Requisitos](#requisitos)
5. [Instalación](#instalacion)
6. [Configuración](#configuracion)
7. [Arquitectura del proyecto](#arquitectura)
8. [Funcionalidades](#funcionalidades)
9. [Capturas de pantalla](#capturas)
10. [Base de datos](#base)
11. [API](#api)
12. [Pruebas realizadas](#pruebas)
13. [Despliegue](#despliegue)
14. [Equipo](#equipo)
15. [Licencia](#licencia)



# Descripción

First Action is a mobile application that helps users take control of their wardrobe. It also provides daily outfit recommendations based on the user's clothing and the current weather.


# Objetivos

The main goal of First Action is to help users manage their wardrobe efficiently and discover new daily outfit combinations based on their available clothing and weather conditions.


# Technologies

The following technologies will be used in the development of this project:

 - JDK 21(Backend)
- Kotlin o flutter
- Figma(Diseño)
- Mysql(Base de datos)




# Requisitos


# Instalación

# Architecture of the Project


##### Layers


#### Project Structure

app/src/main/java/com/FirstAcion/
├── FirstActionApp.kt               # Application (@HiltAndroidApp)
├── MainActivity.kt                 # setContent { OutfitTheme { AppNavHost() } }
│
├── di/                             # Inyección de dependencias (Hilt)
│   ├── DatabaseModule.kt
│   ├── NetworkModule.kt
│   └── RepositoryModule.kt
│
├── data/
│   ├── local/                      # Room
│   │   ├── AppDatabase.kt
│   │   ├── entity/                 # UsuarioEntity, PrendaEntity, CategoriaEntity,
│   │   │                           # RangoTemperaturaEntity, ConjuntoEntity,
│   │   │                           # ConjuntoPrendaCrossRef (tabla intermedia)
│   │   ├── dao/                    # UsuarioDao, PrendaDao, ConjuntoDao...
│   │   └── relation/               # ConjuntoConPrendas (@Relation)
│   ├── remote/                     # API del tiempo (p. ej. Open-Meteo, sin API key)
│   │   ├── WeatherApi.kt
│   │   └── dto/WeatherDto.kt
│   ├── repository/                 # Implementaciones: PrendaRepositoryImpl...
│   └── mapper/                     # Entity/DTO -> modelo de dominio
│
├── domain/
│   ├── model/                      # Usuario, Rol, Prenda, Conjunto, Clima
│   ├── repository/                 # Interfaces
│   └── usecase/                    # RecomendarOutfitUseCase, ObtenerClimaUseCase...
│
├── ui/
│   ├── theme/                      # Color.kt, Type.kt, Theme.kt
│   ├── navigation/                 # Routes.kt, AppNavHost.kt, BottomBar.kt
│   ├── components/                 # Composables reutilizables (PrendaCard, ClimaCard, EmptyState...)
│   └── feature/
│       ├── auth/                   # LoginScreen, RegisterScreen, AuthViewModel, AuthUiState
│       ├── home/                   # Clima actual + outfit recomendado
│       ├── armario/                # Lista de prendas, PrendaFormScreen (alta/edición)
│       ├── conjuntos/              # Conjuntos guardados y detalle
│       ├── perfil/                 # Datos del usuario, cerrar sesión
│       └── admin/                  # Gestión de usuarios (solo rol administrador)
│
└── util/


# Base de datos 

# Equipo

#### Authors

 Project is being developed by : 
   - Carles Mora Javaloyes

# Licencia



