# Bocado

## ¿Qué es Bocado?

Bocado es una aplicación móvil para Android que permite a los usuarios consultar restaurantes, conocer sus características, guardarlos como favoritos y compartir sus opiniones mediante calificaciones y comentarios.

El objetivo de la aplicación es facilitar la búsqueda de restaurantes y ayudar a los usuarios a conocer las experiencias de otras personas.

## ¿Por qué se eligió este proyecto?

Se eligió desarrollar Bocado porque permite reunir en una sola aplicación información útil sobre restaurantes y las opiniones de sus visitantes. Además, ofrece una forma sencilla de guardar lugares favoritos y consultar las experiencias de otros usuarios.

## Requisitos

Para utilizar la aplicación se necesita:

- Un dispositivo Android con versión 7.0 o superior.
- Conexión a Internet.
- Permisos para instalar aplicaciones descargadas fuera de Play Store.

Para desarrollar el proyecto se necesita:

- Android Studio.
- JDK 17.
- Gradle (se utiliza el Gradle Wrapper incluido en el proyecto).
- Una cuenta de Firebase.
- Un proyecto de Firebase configurado con Authentication y Cloud Firestore.

## Instalación

La aplicación se puede descargar directamente desde GitHub:

[**Descargar Bocado.apk**](https://github.com/202500121-collab/App_Bocado1/releases/latest/download/Bocado.apk)

Después de descargar el archivo:

1. Abrir el archivo `Bocado.apk` desde el dispositivo Android.
2. Autorizar la instalación si el dispositivo lo solicita.
3. Esperar a que termine la instalación.
4. Abrir Bocado e iniciar sesión o crear una cuenta.

## ¿Cómo funciona?

Bocado cuenta con cuatro secciones principales:

- **Inicio:** permite consultar y buscar restaurantes registrados en la aplicación.
- **Guardados:** muestra los restaurantes que el usuario ha agregado a sus favoritos.
- **Opinar:** permite calificar restaurantes con una puntuación de 1 a 5 estrellas y agregar un comentario opcional.
- **Perfil:** permite consultar la información de la cuenta del usuario.

Al seleccionar un restaurante se puede consultar su descripción, dirección, horario, teléfono y fotografías. También se puede abrir su ubicación mediante Google Maps.

Cada usuario puede registrar su opinión sobre un restaurante y actualizarla o eliminarla posteriormente.

Las opiniones se almacenan en Firestore con información como:

- `actualizadoEn`: fecha de la última actualización.
- `autorNombreUsuario`: nombre del usuario.
- `comentario`: texto de la opinión.
- `creadoEn`: fecha de creación.
- `estrellas`: calificación otorgada.
- `restauranteId`: identificador del restaurante.
- `uid`: identificador del usuario.

## Tecnologías utilizadas

- **Kotlin:** lenguaje de programación.
- **Android Studio:** entorno de desarrollo.
- **Jetpack Compose:** creación de las interfaces de usuario.
- **Firebase Authentication:** registro e inicio de sesión.
- **Cloud Firestore:** almacenamiento de restaurantes, usuarios, favoritos y opiniones.
- **Gradle:** administración y compilación del proyecto.
- **GitHub Actions:** automatización de la compilación y publicación del APK.

## Desarrollar el proyecto

Para obtener el código fuente:

```bash
git clone https://github.com/202500121-collab/App_Bocado1.git
```

Después:

1. Abrir Android Studio.
2. Seleccionar **Open** y elegir la carpeta `App_Bocado1`.
3. Esperar a que Gradle sincronice el proyecto.
4. Si la configuración de Firebase no está incluida, agregar el archivo `google-services.json` correspondiente al proyecto de Firebase dentro de la carpeta `app`.
5. Ejecutar la aplicación desde Android Studio.

## Compilar el proyecto

Para generar el APK de depuración desde la terminal de Android Studio:

**Windows:**

```bash
.\gradlew.bat assembleDebug
```

**Linux o macOS:**

```bash
./gradlew assembleDebug
```

El archivo APK generado se encuentra en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Releases automáticos

El repositorio cuenta con un workflow de GitHub Actions ubicado en `.github/workflows`.

Este workflow se ejecuta automáticamente cuando se realizan cambios y se suben a la rama `main`.

Sus funciones son:

1. Descargar el código del repositorio.
2. Configurar Java y Gradle.
3. Compilar la aplicación Android.
4. Renombrar el archivo generado como `Bocado.apk`.
5. Crear una nueva Release en GitHub y adjuntar el APK.

La aplicación se genera como APK de depuración (`assembleDebug`).

### Descargar la última versión

El enlace permite descargar directamente el APK de la última Release publicada:

[https://github.com/202500121-collab/App_Bocado1/releases/latest/download/Bocado.apk](https://github.com/202500121-collab/App_Bocado1/releases/latest/download/Bocado.apk)

## Repositorio

Código fuente de Bocado:

[https://github.com/202500121-collab/App_Bocado1](https://github.com/202500121-collab/App_Bocado1)
