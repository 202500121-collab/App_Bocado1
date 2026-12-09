# Bocado — guía del proyecto

Aplicación Android (Kotlin + Jetpack Compose) para descubrir restaurantes de Díaz Ordaz, Tamaulipas,
calificarlos y guardar favoritos. Usa solo servicios gratuitos de Firebase (plan Spark).

## Servicios usados
- **Firebase Authentication** (correo y contraseña). Firebase guarda las credenciales; la app nunca guarda contraseñas.
- **Cloud Firestore**. Colecciones: `usuarios`, `restaurantes`, `opiniones`, `favoritos`.
- Las fotos de los restaurantes están dentro de la app (`app/src/main/res/drawable`).
- No se usa: Firebase Storage, Cloud Functions, notificaciones push, mapa integrado ni Google Sign-In.

## Archivos importantes
| Archivo | Para qué sirve |
|---|---|
| `app/google-services.json` | Conecta la app con tu proyecto de Firebase. Cópialo a `app/` en cada copia nueva del proyecto. |
| `firestore.rules` | Reglas de seguridad. Se pegan en Firebase → Firestore → Reglas → Publicar. |
| `app/src/main/res/drawable/` | Fotos de restaurantes y la imagen predeterminada. |

## Índice obligatorio de Firestore (se crea una sola vez)
Firestore → Índices → Compuestos → Crear índice:
- Colección: `opiniones`
- Campos: `restauranteId` Ascendente, `estrellas` Ascendente
- Ámbito: Colección

Sin este índice no se calcula el promedio de calificaciones.

## Agregar un restaurante
1. Foto: ~1000 px de ancho, menos de 300 KB, WebP o JPG. Nombre en minúsculas, sin espacios ni acentos ni guiones
   (ejemplo: `tacos_la_esquina_1.webp`). Cópiala a `app/src/main/res/drawable/`.
2. Firestore → colección `restaurantes` → Agregar documento. ID corto en minúsculas con guion bajo (`tacos_la_esquina`).
3. Campos:
   - `nombre`, `categoria`, `descripcion`, `direccion`, `horario`, `telefono` (opcional): tipo **string**.
   - `fotos`: tipo **array** con strings, sin extensión (`tacos_la_esquina_1`).
   - `destacado` y `esDemo`: tipo **boolean** (`esDemo` en `false` para datos reales).
4. Escribe la categoría siempre igual (`Taquería`, no `Taqueria`): cada variante crea un filtro distinto.
5. Ejecuta la app de nuevo con **Run** para que incluya la foto nueva.

## Compartir la app para probarla en otros teléfonos
Android Studio → Build → Build Bundle(s) / APK(s) → Build APK(s). El archivo queda en
`app/build/outputs/apk/debug/app-debug.apk`. Se instala en otro teléfono permitiendo "instalar apps de origen desconocido".

## Límites gratuitos de Firebase (plan Spark)
Aproximadamente 50 000 lecturas, 20 000 escrituras y 20 000 borrados al día en Firestore. Si se superan,
las consultas fallan hasta el día siguiente: no se genera ningún cargo porque el proyecto no tiene facturación.

## Pendiente por decisión del dueño
- Recuperación de contraseña (no implementada).
- Nombres de usuario únicos (hoy pueden repetirse; la identidad real es el UID).
- Publicar en Google Play (requiere cuenta de desarrollador de pago).
