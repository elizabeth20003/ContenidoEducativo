# Contenido Educativo

Prototipo de aplicación móvil educativa construido con **Kotlin**, **Jetpack Compose** y la estructura de proyecto de **Kotlin Multiplatform**. Permite elegir una materia para empezar a aprender y consultar el resultado de las evaluaciones de los estudiantes.

El proyecto incluye un conjunto de **pruebas de interfaz (UI tests) con Compose Testing** que verifican el comportamiento de la pantalla principal.

> **Estado:** prototipo. Las pantallas usan datos de ejemplo y la lógica vive por ahora en el módulo de Android. El módulo `shared` mantiene la base de Kotlin Multiplatform para llevar la lógica común a otras plataformas más adelante.

## Funcionalidades

- **Pantalla de materias:** lista de materias (Matemáticas, Español, Ciencias Sociales, Ciencias Naturales, Estadística y Ética), cada una con su icono, su color y un botón **Entrar**.
- **Pantalla de resultados:** listado de evaluaciones con estado y porcentaje de progreso, y un panel de análisis con respuestas correctas, incorrectas, sin responder y tiempo total.
- **Componentes reutilizables:** encabezado, pie de página y tarjeta base compartidos entre pantallas.

## Pruebas de interfaz

Las pruebas están en `androidApp/src/androidTest/java/android/HomeScreenTest.kt` y usan `createComposeRule` con el runner `AndroidJUnit4`.

| Prueba | Qué verifica |
| --- | --- |
| `homeScreen_displaysTitle` | El título **CONTENIDO EDUCATIVO** se muestra al abrir la pantalla. |
| `subjectCard_clicksOnEnterButton` | La tarjeta de una materia se dibuja y su botón **Entrar** responde al clic. |
| `subjectList_isDisplayed_afterDataIsLoaded` | Todas las materias del repositorio aparecen en pantalla (con espera de hasta 5 s). |
| `subjectList_loadsWithDelay` | Hay exactamente un botón **Entrar** por cada materia disponible. |
| `lazyColumn_displaysSubjectsAndCanScroll` | La lista muestra la primera materia, se puede desplazar y llega hasta la última. |
| `debug_printSemanticsTree` | Imprime el árbol de semántica en el log, como apoyo para depurar. |

Para ejecutarlas necesitas un emulador o un dispositivo Android conectado:

```bash
./gradlew :androidApp:connectedAndroidTest
```

## Tecnologías

| Área | Herramientas |
| --- | --- |
| Lenguaje | Kotlin 2.2 |
| Interfaz | Jetpack Compose 1.9 · Material 3 |
| Estructura | Kotlin Multiplatform (`androidApp`, `shared`, `iosApp`) |
| Pruebas | Compose UI Test (JUnit4) · AndroidX Test · Espresso · UI Automator |
| Build | Gradle · Android Gradle Plugin 8.10 |

Requisitos de Android: `minSdk 24` (Android 7.0), `targetSdk 35`.

## Estructura del proyecto

```
ContenidoEducativo/
├── androidApp/
│   └── src/
│       ├── main/java/com/elizabeth/contenidoeducativo/android/
│       │   ├── MainActivity.kt
│       │   ├── HomeScreen.kt          # pantalla de materias
│       │   ├── ResultScreen.kt        # pantalla de resultados
│       │   ├── MyApplicationTheme.kt
│       │   ├── components/            # Header, Footer, BaseCard
│       │   ├── data/                  # Subject, SubjectRepository
│       │   └── utils/                 # navegación
│       └── androidTest/java/android/
│           └── HomeScreenTest.kt      # pruebas de interfaz
├── shared/                            # código común de Kotlin Multiplatform
└── iosApp/                            # punto de entrada de iOS
```

## Cómo ejecutarlo

1. Abre la carpeta del proyecto en **Android Studio**.
2. Espera a que Gradle sincronice.
3. Ejecuta la configuración `androidApp` en un emulador o dispositivo.

Desde la terminal:

```bash
./gradlew :androidApp:installDebug
```

## Próximos pasos

- Llevar los modelos y el repositorio de materias al módulo `shared`.
- Reemplazar los datos de ejemplo por datos reales (base de datos local o API).
- Conectar la navegación entre la pantalla de materias y la de resultados.
- Agregar pruebas para la pantalla de resultados.
