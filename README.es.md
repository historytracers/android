[![Contributor Covenant](https://img.shields.io/badge/Contributor%20Covenant-2.1-4baaaa.svg)](CODE_OF_CONDUCT.md)
![CodeRabbit Pull Request Reviews](https://img.shields.io/coderabbit/prs/github/historytracers/android?utm_source=oss&utm_medium=github&utm_campaign=historytracers%2Fandroid&labelColor=171717&color=FF570A&link=https%3A%2F%2Fcoderabbit.ai&label=CodeRabbit+Reviews)

# android

History Tracers es un proyecto educativo público y de código abierto que enseña contenido interdisciplinario a través de aplicaciones Android.

## Requisitos previos

- Java Development Kit (JDK) 17 o superior
- Android SDK (compileSdk 34, minSdk 26)
- Android SDK build tools

## Compilación

Use el script de compilación multiplataforma (requiere JDK 17+ y Android SDK):

```sh
./build-android.sh      # Linux, macOS, Git Bash / MSYS2
```

En Windows (PowerShell):

```powershell
.\build-android.ps1
```

De forma predeterminada, `build-android.sh` genera solo el APK de debug, usado para instalar y depurar la app en un dispositivo o emulador. Pase `--release` para generar solo la versión enviada a Google Play: el AAB release, copiado a `app/release/` cuando las credenciales de firma están configuradas (en PowerShell, pase `-DoRelease` a `build-android.ps1`):

```sh
./build-android.sh --release      # Linux, macOS, Git Bash / MSYS2
```

En Windows (PowerShell):

```powershell
.\build-android.ps1 -Release -DoRelease
```

O abra el proyecto en Android Studio y sincronice Gradle.

## Pruebas automáticas

Las pruebas de `app/src/test` se ejecutan en el ordenador, sin teléfono ni emulador. Comprueban todos los archivos de las lecciones, las tres traducciones, las fechas, la puntuación, la racha, la copia de seguridad y las preguntas de Sí o No:

```sh
./gradlew testDebugUnitTest      # Linux, macOS, Git Bash / MSYS2
```

En Windows (PowerShell):

```powershell
.\gradlew.bat testDebugUnitTest
```

Cuando una prueba falla, el informe en `app/build/reports/tests/testDebugUnitTest/index.html` muestra todos los problemas. Las pruebas solo se ejecutan solas en una nueva versión: `bundleRelease` las ejecuta primero y se detiene si alguna falla, y GitHub las ejecuta cuando se publica una release (`.github/workflows/tests.yml`).

## Prueba de la compilación

Después de una compilación exitosa, el APK se genera en:

```sh
app/build/outputs/apk/debug/historytracers-debug.apk
```

La compilación predeterminada de PowerShell también genera el App Bundle (AAB) de debug en:

```sh
app/build/outputs/bundle/debug/historytracers-debug.aab
```

`./build-android.sh --release` genera solo la versión de Google Play: `app/build/outputs/bundle/release/historytracers-release.aab`. `.\build-android.ps1 -Release -DoRelease` genera los dos artefactos release: `app/build/outputs/apk/release/historytracers-release.apk` y `app/build/outputs/bundle/release/historytracers-release.aab`. En PowerShell, `-Release` solo genera únicamente el APK release, y `-DoRelease` solo genera el APK y el AAB de debug más el AAB release. Al final de cada ejecución, `build-android.sh` muestra la versión generada (`versionName` y `versionCode` de `app/build.gradle.kts`). Suba el AAB a Google Play; siga usando el APK para instalaciones directas en dispositivos, ya que los archivos AAB no se pueden instalar directamente con `adb install`.

Después de una compilación exitosa con `--release` (`-DoRelease` en PowerShell), el AAB release y el archivo de mapeo de R8 también se copian a `app/release/` (`historytracers-release.aab` y `mapping.txt`), listos para el envío en Play Console. Esta copia solo ocurre cuando la firma release está configurada, mediante `keystore.properties` en la raíz del proyecto (claves `ht.store.file`, `ht.store.password`, `ht.key.alias`, `ht.key.password`) o las variables de entorno `HT_*` equivalentes; de lo contrario, el bundle queda sin firmar y solo se muestra la ruta generada por Gradle.

El AAB release es lo que Google Play entrega a los usuarios, por eso solo se puede generar a partir del código fusionado: `bundleRelease` ejecuta la verificación Gradle `verifyReleaseSource`, que falla a menos que el árbol de trabajo esté limpio (sin archivos sin commit o sin seguimiento), el submódulo `common` esté en el commit registrado en el repositorio y `HEAD` sea `origin/main` (los scripts ejecutan `git fetch origin main` antes). Antes de compilar, los scripts borran los archivos copiados anteriormente, para que `app/release/` nunca contenga un bundle antiguo, y escriben `app/release/BUILD-INFO.txt` con el commit, el commit de `common` y el `versionCode`/`versionName` del bundle copiado. Aumente el `versionCode` en `app/build.gradle.kts` antes de cada envío: Google Play solo actualiza los dispositivos a un `versionCode` mayor. Para un bundle de prueba local que no se enviará, pase `"-Pht.allowUnmergedRelease=true"` a Gradle (entre comillas, para que PowerShell no divida el argumento).

Instálelo en un dispositivo o emulador conectado:

```sh
adb install app/build/outputs/apk/debug/historytracers-debug.apk
```

El AAR de la biblioteca común se genera en:

```sh
common/src/android/build/outputs/aar/common-debug.aar
```

## Firma de la compilación release

Sin credenciales de firma, la compilación release no está firmada (sirve para pruebas locales, no para subidas a Play Store). Para firmarla, cree un keystore:

```sh
keytool -genkeypair -v -keystore historytracers.keystore -alias historytracers -keyalg RSA -keysize 2048 -validity 10000
```

Luego cree un archivo `keystore.properties` (ignorado por git) en la raíz del proyecto:

```properties
ht.store.file=/ruta/absoluta/a/historytracers.keystore
ht.store.password=<contraseña-del-almacén>
ht.key.alias=historytracers
ht.key.password=<contraseña-de-la-clave>
```

Como alternativa, defina las variables de entorno `HT_STORE_FILE`, `HT_STORE_PASSWORD`, `HT_KEY_ALIAS` y `HT_KEY_PASSWORD` con los mismos valores.

## Sincronización con Google Drive

La opción **Sincronización con Google Drive** (desactivada por defecto) guarda una copia de seguridad JSON de la puntuación, la racha y las preferencias del usuario como `History Tracers Backup.json` en su propio Google Drive. No interviene ningún servidor de History Tracers: la aplicación llama directamente a la API REST de Google Drive con un token OAuth obtenido mediante el inicio de sesión de Google, usando el alcance `drive.file`. Ese alcance permite a la aplicación acceder a los archivos que ella crea o que el usuario comparte explícitamente con ella; la aplicación lo usa para crear y actualizar el archivo de copia de seguridad.

El publicador configura esto una sola vez en Google Cloud Console:

1. Cree (o reutilice) un proyecto de Google Cloud.
2. Habilite la **Google Drive API** para ese proyecto.
3. Configure la **pantalla de consentimiento de OAuth** y añada el alcance `https://www.googleapis.com/auth/drive.file`. Si la audiencia es **Externa** y la aplicación está en **Pruebas**, solo los usuarios añadidos como probadores pueden autorizar la sincronización con Drive: añada los usuarios como probadores o publique la aplicación y complete la verificación que corresponda.
4. Cree un **ID de cliente OAuth 2.0** de tipo **Android** para el id de aplicación `com.historytracers.app`, uno por cada certificado de firma, y registre la huella SHA-1 de ese certificado. Registre el certificado de debug, el de release/upload y, cuando la firma de Play use una clave diferente, la huella SHA-1 del certificado de firma de la aplicación que aparece en Play Console en *Probar y publicar → Integridad de la app*.

    La huella de debug se puede obtener con:

    ```sh
    keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
    ```

No se necesita `google-services.json`: los servicios de Google Play resuelven el cliente OAuth de Android por el nombre del paquete y el certificado de firma. Hasta que se registre un cliente coincidente, la opción sigue visible; si el inicio de sesión falla, Ajustes muestra el aviso para iniciar sesión con Google y sincronizar el progreso.

## Estructura del proyecto

| Ruta                  | Descripción                                                             |
|-----------------------|-------------------------------------------------------------------------|
| `app/`                | Módulo principal de la aplicación Android (Jetpack Compose, Material 3) |
| `common/`             | Definiciones de tipos de datos compartidos (submódulo Git)              |
| `common/src/android/` | Biblioteca Android con todas las clases Java mapeadas a JSON (Gson)     |
