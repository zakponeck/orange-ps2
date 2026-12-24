# Orange PS2

Fork público de **ARMSX2** (GPL-3.0), basado en **PCSX2**. Créditos del núcleo:
PCSX2 y ARMSX2 y sus contribuidores. Marca Orange PS2: **zakponeck**
(vargvikernes05@gmail.com).

- No incluye juegos ni BIOS. Importa tu BIOS de tu propia consola y tus juegos.
- Paquete propio `com.zakponeck.orangeps2`, versión 1.0.0, Android 8+ arm64.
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
