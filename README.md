# ATON HI-RES PLAYER

Proyecto Android inicial (Kotlin + Media3/ExoPlayer) para reproducción local Hi-Res.

## Estructura

- `app/src/main/java/com/aton/hiresplayer/MainActivity.kt`: lógica principal.
- `app/src/main/res/layout/activity_main.xml`: UI oscura estilo premium.
- `app/build.gradle.kts`: configuración Android + dependencias Media3.

## Funciones incluidas

- Selección de archivo de audio local (`audio/*`) con Storage Access Framework.
- Controles: Play, Pause y Stop.
- Muestra nombre de archivo y formato estimado (FLAC, WAV, MP3, AAC/M4A).
- Tema oscuro obsidiana con detalles dorados.
- Base lista para ampliar con biblioteca, carátulas, EQ, DAC USB y modo audiophile.

## Compilar APK debug

### Android Studio
1. Abrir la carpeta del proyecto.
2. Esperar sincronización Gradle.
3. Ejecutar: **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK en: `app/build/outputs/apk/debug/app-debug.apk`.

### AndroidIDE
1. Importar el proyecto como Gradle.
2. Sincronizar dependencias.
3. Ejecutar tarea `assembleDebug`.

### CLI (si tienes Android SDK configurado)
```bash
./gradlew assembleDebug
```

## Próximos pasos recomendados

- Migrar UI a Jetpack Compose si deseas interfaz avanzada.
- Añadir repositorio de biblioteca musical (MediaStore + Room).
- Integrar ecualizador (AudioEffect API / DSP).
- Detectar capacidades de salida externa (USB DAC, sample rate, bit depth).
- Añadir Bluetooth codec info (incluyendo LDAC cuando el dispositivo lo soporte).
