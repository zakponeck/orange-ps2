# Orange PS2

Fork público de **ARMSX2** (GPL-3.0), basado en **PCSX2**. Créditos del núcleo:
PCSX2 y ARMSX2 y sus contribuidores. Marca Orange PS2: **zakponeck**
(vargvikernes05@gmail.com).

- No incluye juegos ni BIOS. Importa tu BIOS de tu propia consola y tus juegos.
- Paquete propio `com.zakponeck.orangeps2`, versión 1.1.2, Android 8+ arm64.
- Descarga: GitHub Releases de este repo y página Orange
  https://zakponeck.github.io/orange-emuladores/
- Licencia: GPL-3.0 (ver COPYING.GPLv3). El código fuente es este repo.

## Perfil recomendado realme C75 (Helio G92 Max, Mali-G52)

- Resolución interna **1x nativa** (1.25x solo si sobra FPS; 2x castiga la Mali-G52).
- Renderer Vulkan primero; si un juego falla o va peor, probar OpenGL por juego.
- Sin filtros pesados ni shaders; vsync y frame pacing por defecto del núcleo.
- Juegos en CHD para arranque/carga más rápida (no sube FPS).
- Si calienta: bajar a perfil ligero por juego antes que subir resolución.
- Comparar contra NetherSX2 Classic en la misma escena 3 min: FPS, audio, calor.
  Compilado no es probado: falta esa prueba en el C75 de Brandon.

## Perfil ligero para 4 GB de RAM

- Instalación nueva en un equipo de 4 GB (o gama baja): arranca sola con el
  perfil ligero. En cualquier equipo se aplica con un toque en
  Ajustes → Rendimiento → «Perfil ligero para 4 GB de RAM».
- Qué hace: resolución interna nativa 1x, precarga de texturas parcial (no
  completa), sin precargar el disco ni texturas de reemplazo en RAM, mezcla
  mínima, sin mipmaps de hardware, sin anisotrópico, sin FXAA/shaders/
  postprocesado y sin memoria extra de devkit.
- Honesto: ayuda a que quepa y corra en 4 GB, no garantiza que todo juego
  vaya fluido; PS2 pide CPU/GPU según el juego. Cierra apps en segundo plano,
  usa CHD y prueba Vulkan primero, OpenGL por juego si falla.

## Pulido v1.1.0

- Acciones rápidas visibles sobre las portadas: 🎲 Aleatorio (de la vista
  actual, sin repetir el anterior), ▶ Continuar (último juego) y
  ↺ Limpiar filtros cuando hay búsqueda/categoría/arcade activo.
- La biblioteca dice «Mostrando X de Y juegos» al filtrar, en la cabecera
  y junto a las acciones rápidas.
- Salir y Acerca de ya dicen Orange PS2 (los créditos ARMSX2/PCSX2 se
  quedan, son del núcleo).

## Pulido v1.1.2

- **🔎 Búsqueda sin acentos:** «pokemon» encuentra «Pokémon» y «futbol»
  encuentra «Fútbol», en título, título en inglés, orden, serial y formato.
- La biblioteca ya no se reconstruye entera cuando la búsqueda no cambió.
- Solo main (sin la rama Máxima velocidad), núcleo y perfil ligero 4 GB sin
  cambios, misma firma: instala encima. Compilado en CI no es probado:
  falta prueba/benchmark en el realme C75.

## Pulido v1.1.1

- Doble toque rápido en un juego (portada, Continuar o Aleatorio) ya no
  reinicia la consola al arrancar: el segundo toque se ignora.
- Un diálogo de confirmación abierto ya no es reemplazado por otro al tocar
  dos acciones seguidas (menú clásico y modo PS2).
- El botón de pausa/menú se puede mover y redimensionar en Editar controles,
  pero ya no se puede ocultar (los demás botones sí, uno por uno); un diseño
  guardado con el menú oculto vuelve a mostrarlo. Reiniciar juego sigue en
  ese menú, con confirmación.
- «Limpiar filtros» también aparece cuando hay juegos ocultos y los vuelve a
  mostrar, para volver de verdad a toda la biblioteca.
- «Liberar espacio (caché)» en Ajustes → Mantenimiento: borra solo cachés de
  shaders y miniaturas, nunca juegos, BIOS ni partidas.
- Juegos por referencia desde tu carpeta, sin copiarlos a datos de la app:
  ISO, CHD, CSO, ZSO, GZ, BIN, MDF, IMG, NRG, DUMP y ELF. Un ZIP con un
  disco dentro no es formato de disco PS2: descomprímelo o usa CHD/CSO.
- Crédito en español corregido: fork público (ya no dice privado).
