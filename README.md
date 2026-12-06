# AETHERIUM IMAGENES — Asset & Menu Catalog

Mod Fabric cliente 1.21.4 / Java 21 para el catálogo visual: iconos originales, retratos estilo Minecraft, layouts JSON y animaciones.

Cada raza, clase, habilidad, rango, divinidad, facción, criatura, montura y profesión tendrá identidad gráfica propia. PNG transparente con variantes normal, hover, seleccionado, bloqueado y desactivado. No usar objetos vanilla como sustitutos de logotipos.

Versión actual: `0.3.11`.

El adaptador PACK considera exitoso cualquier dibujo completado, tanto en estado normal como hover; así evita superponer un segundo botón de fallback.

**Uso de habilidades:** mantener presionado primero el clic izquierdo y, sin soltarlo, pulsar un número del 1 al 8. Ejemplo: mantener clic izquierdo + pulsar `4` solicita la habilidad del espacio 4. El número se intercepta antes de que Minecraft cambie la barra rápida; un número pulsado sin mantener el clic izquierdo conserva el comportamiento vanilla. En menús, pantallas de título o sin conexión al canal AETHERIUM, las teclas numéricas no se interceptan.

El mod envía únicamente `skillbar.cast:<slot>`. CONTROLGUI enruta la solicitud a Skill-Forge, que valida ranura, habilidad equipada, clase, requisitos, coste y enfriamiento. Si el servidor no puede enrutarla, la interfaz muestra el rechazo recibido. La combinación no cambia el objeto que ya está en la mano.

Ver `docs/ASSET-SCHEMA.md` y `docs/PROTOCOL.md`.

Los catálogos vienen del servidor; las selecciones muestran confirmación verde o rechazo rojo únicamente tras recibir la respuesta autoritativa. Retratos de personaje: 95–100% de opacidad; fondos heredados: 100%. ESC y Cerrar regresan a la pantalla de origen cuando se abre desde GUI-MOD.
