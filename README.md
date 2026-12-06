# AETHERIUM IMAGENES — Asset & Menu Catalog

Mod Fabric cliente 1.21.4 / Java 21 para el catálogo visual: iconos originales, retratos estilo Minecraft, layouts JSON y animaciones.

Cada raza, clase, habilidad, rango, divinidad, facción, criatura, montura y profesión tendrá identidad gráfica propia. PNG transparente con variantes normal, hover, seleccionado, bloqueado y desactivado. No usar objetos vanilla como sustitutos de logotipos.

Versión actual: `0.3.7`.

**Uso de habilidades:** mantener presionado el número de la ranura (1–8) y hacer clic izquierdo. Ejemplo: `4 + clic izquierdo` activa el espacio 4. Un toque rápido del número sigue seleccionando la ranura vanilla normalmente; al mantenerlo para lanzar una habilidad, el mod restaura la ranura anterior y cancela el ataque vanilla para que no golpees ni rompas bloques accidentalmente.

Ver `docs/ASSET-SCHEMA.md`.

El cliente envía únicamente `skillbar.cast:<slot>`; Skill-Forge y CONTROLGUI validan la ranura y la habilidad en el servidor. No se ejecutan habilidades si no hay conexión con el canal AETHERIUM.

Los catálogos vienen del servidor; las selecciones muestran confirmación verde o rechazo rojo únicamente tras recibir la respuesta autoritativa. Retratos de personaje: 95–100% de opacidad; fondos heredados: 100%. ESC y Cerrar regresan a la pantalla de origen cuando se abre desde GUI-MOD.
