# Orange PS2 — compilación pública

Repo **público** `zakponeck/orange-ps2`, fork de ARMSX2/PCSX2 (GPL-3.0).
Release pública en GitHub y ficha en la página Orange; sin tiendas.

## Activar el workflow Android (una vez, desde la web)

El token CLI no tiene scope `workflow`, así que el archivo listo en
`docs/orange-ps2-android.yml` se copia a mano:

1. GitHub → repo público → **Actions** → *New workflow* → *set up a workflow yourself*
   (o **Add file → Create new file** con ruta `.github/workflows/orange-ps2-android.yml`).
2. Pegar el contenido íntegro de `docs/orange-ps2-android.yml` y commitear a `main`.
3. Actions → **Orange PS2 Android** → *Run workflow*.
4. Al terminar, descargar el artefacto `orange-ps2-android-arm64` (el APK) desde la corrida y publicarlo en Release.

El `ci.yml` actual solo lista el repo; no compila. No copiar los workflows de upstream
(`nightly.yml`, `release.yml`, etc.): publicarían releases en este repo.

## Firma

- Llave privada propia ya creada y guardada **solo** en secrets privados del repo:
  `ORANGE_KEYSTORE_BASE64`, `ORANGE_STORE_PASSWORD`, `ORANGE_KEY_ALIAS`, `ORANGE_KEY_PASSWORD`.
- SHA-256 del certificado: `BE:F7:D7:93:FF:21:D0:B2:CD:8A:77:DD:AF:EB:43:80:31:27:EC:FC:84:24:5F:80:29:44:9F:83:D5:0C:09:E8`
- Nunca commitear la llave ni la contraseña (`.gitignore` ya cubre `*.jks` y
  `armsx2_keystore.properties`). Con esta firma, cada APK nuevo instala encima del anterior.
- Paquete `com.zakponeck.orangeps2`, versión 1.0.0 (versionCode 1). Subir `versionCode`
  en `platforms/android/gradle.properties` en cada APK que se instale encima.

## Actualizaciones

El updater interno de upstream quedó **apagado** (`IN_APP_UPDATER=false` en el flavor
github): apuntaba a releases de ARMSX2 (otro paquete). Actualizar = compilar artefacto
nuevo, publicar Release e instalarlo encima.

## Qué ya trae ARMSX2 (no duplicado)

Biblioteca con portadas, estados guardados, controles táctiles movibles/tamaño y skins,
captura de pantalla, respaldo/exportar configuración y estados (sin juegos ni BIOS),
ajustes por juego (renderer Vulkan/OpenGL y escala por título), y **↺ Restart visible**
en el menú en juego con confirmación. Agregado Orange: preset de un toque
**Orange PS2 · perfil realme C75** en Ajustes → Renderer (Vulkan 1x / OpenGL 1x,
sin upscalers ni CAS, respeta alcance global o por juego).

## Benchmark en el C75 (pendiente, lo hace Brandon)

1. Instalar el APK del artefacto; importar **su** BIOS y **sus** juegos (CHD recomendado).
2. Aplicar preset C75 Vulkan 1x; misma escena 3 min contra NetherSX2 Classic:
   FPS, audio, calor. Si un juego falla o va peor, preset C75 OpenGL 1x solo para ese juego.
3. Probar: ↺ Restart con confirmación, estado guardar/cargar, captura, respaldo exportar.
4. Compilado no es probado hasta esa prueba en el teléfono.
