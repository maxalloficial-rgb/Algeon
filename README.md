
# Algeon

Algeon es una aplicación educativa diseñada para estudiantes de primaria, enfocada en la enseñanza de matemáticas a través de la gamificación y herramientas interactivas.

La aplicación utiliza una mascota dragón que los estudiantes deben cuidar, alimentar y jugar con ella. Esta mecánica hace que los estudiantes quieran entrar a la aplicación repetidamente. Aprovechando su atención y motivación, Algeon enseña matemáticas mediante acertijos, mini juegos y ejercicios prácticos.


## ¿Qué hace la aplicación?

* Mascota interactiva: los estudiantes cuidan, alimentan y personalizan su dragón usando monedas que ganan al resolver ejercicios matemáticos.

* Linajes de dragón: según la actitud y desempeño del estudiante, se le asigna un linaje de dragón (rojo, amarillo o verde), creando un sentido de identidad y motivación.

* Actividades matemáticas: ejercicios adaptativos, cuestionarios y mini juegos que refuerzan conceptos matemáticos de manera práctica y divertida.

* IA educativa: los docentes pueden subir documentos y los estudiantes hacer preguntas directamente sobre el contenido, recibiendo respuestas personalizadas en tiempo real.

* Clases y gestión docente: los docentes pueden crear clases, asignar actividades, evaluar progreso y generar reportes automáticos.

* Herramientas didácticas integradas:

  * Lluvia de ideas para activar conocimientos previos.

  * Desarrollo de contenidos mediante diapositivas interactivas con ejemplos, gráficos y animaciones.

  * Evaluaciones formativas con retroalimentación inmediata.

  * Trabajos en casa integrados para reforzar el aprendizaje.

* Inclusión educativa: integración de subtítulos y animaciones en lengua de señas para estudiantes con discapacidad auditiva.

* Modalidad a distancia: funciona mediante redes locales, permitiendo su uso en comunidades rurales o con acceso limitado a internet.


## Requerimientos técnicos

* Lenguajes: Java, XML, Groovy

* IDE: Android Studio

* Base de datos: Firebase Realtime Database

* Almacenamiento: Firebase Storage

* Dependencias principales:

  * androidx.legacy:legacy-support-v4

  * de.hdodenhof:circleimageview

  * com.journeyapps:zxing-android-embedded (QR)

  * org.rajawali3d:rajawali (gráficos 3D)

  * pl.droidsonroids.gif:android-gif-drawable
## Instalación

1. Clonar el repositorio:

```bash
   git clone https://github.com/maxalloficial-rgb/Algeon.git
```
2. Abrir el proyecto en Android Studio y esperar la sincronización de Gradle.

3. Configurar Firebase:

  - Crear un proyecto en Firebase Console.

  - Agregar la app Android con ``` package com.maxall.algeon.```

  - Descargar ``` google-services.json ``` y colocarlo en ``` Algeon/app/.```

  - Verificar que build.gradle (Project) tenga:

``` classpath 'com.google.gms:google-services:4.3.15'```


  - Aplicar plugin en build.gradle (App):

```bash
apply plugin: 'com.google.gms.google-services'
```


4. Sincronizar Gradle.

Ejecutar la app en un dispositivo Android o emulador.
    
## Uso
#### Para estudiantes

* Interactuar con la mascota dragón, resolver acertijos y ganar monedas.

* Consultar documentos subidos por el docente y hacer preguntas mediante IA.

* Recibir retroalimentación inmediata según desempeño.

* Progreso visual y asignación de linajes de dragón según actitud y resultados.

#### Para docentes

* Crear y gestionar clases y múltiples salas.

* Subir documentos y actividades matemáticas.

* Usar herramientas didácticas: lluvia de ideas, diapositivas interactivas, cuestionarios y trabajos en casa.

* Evaluar estudiantes con reportes automáticos y registro de notas según niveles MINED: AA, AS, AE, AI.

* Implementar subtítulos y animaciones en lengua de señas para inclusión.

* Responder preguntas de los estudiantes mediante IA basada en documentos subidos.
