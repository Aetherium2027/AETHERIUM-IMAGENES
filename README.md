# AETHERIUM IMAGENES — Asset & Menu Catalog

Mod Fabric cliente 1.21.4 / Java 21 para el catálogo visual: iconos originales, retratos estilo Minecraft, layouts JSON y animaciones.

Cada raza, clase, habilidad, rango, divinidad, facción, criatura, montura y profesión tendrá identidad gráfica propia. PNG transparente con variantes normal, hover, seleccionado, bloqueado y desactivado. No usar objetos vanilla como sustitutos de logotipos.

Versión actual: `0.3.18`.

Los retratos de razas y clases se sirven desde `Aetherium-Visual-Assets-0.1.0.jar` (mod complementario opcional). Debe instalarse junto a este mod para cargar `aetherium:textures/gui/profiles/`. Los 62 iconos de evolución se muestran en las fichas de clase cuando el recurso está instalado; si falta, la interfaz conserva el nombre y no inventa una imagen. Los iconos de habilidades también están disponibles en el paquete complementario.

La interfaz ofrece estados normales, hover, seleccionado y desactivado tanto en el renderizador compartido PACK como en el fallback. El botón de confirmación queda desactivado hasta completar la sincronización de los tres catálogos; la primera ficha se enfoca automáticamente y el servidor sigue siendo la autoridad de la selección.

**Uso de habilidades:** mantener presionado primero el clic izquierdo y, sin soltarlo, pulsar un número del 1 al 8. Ejemplo: mantener clic izquierdo + pulsar `4` solicita la habilidad del espacio 4. El número se intercepta antes de que Minecraft cambie la barra rápida; un número pulsado sin mantener el clic izquierdo conserva el comportamiento vanilla. En menús, pantallas de título o sin conexión al canal AETHERIUM, las teclas numéricas no se interceptan.

El mod envía únicamente `skillbar.cast:<slot>`. CONTROLGUI enruta la solicitud a Skill-Forge, que valida ranura, habilidad equipada, clase, requisitos, coste y enfriamiento. Si el servidor no puede enrutarla, la interfaz muestra el rechazo recibido. La combinación no cambia el objeto que ya está en la mano.

Ver `docs/ASSET-SCHEMA.md` y `docs/PROTOCOL.md`.

Los catálogos vienen del servidor; las selecciones muestran confirmación verde o rechazo rojo únicamente tras recibir la respuesta autoritativa. Retratos de personaje: 95–100% de opacidad; iconos de evolución: 100%; fondos heredados: 100%. ESC y Cerrar regresan a la pantalla de origen cuando se abre desde GUI-MOD.


En 0.3.17, los apartados Misiones, Facciones, Mundo y Perfil ya no reutilizan por error la pantalla de Inicio: muestran claramente que su integración de servidor está pendiente. Las fichas conectadas siguen siendo Razas, Clases y Habilidades.


### 0.3.17
- Eliminado el panel lateral permanente «Crónica del viajero» de la pantalla principal para evitar que invada el menú del jugador y del Arquitecto.
- El panel de contenido ahora aprovecha el ancho liberado.
- Botón Cerrar trasladado a la cabecera; ESC sigue cerrando la interfaz.

 
### 0.3.17
- Añadidos emblemas gráficos diferenciados para las ocho secciones de navegación.
- Tarjetas del inicio ahora incluyen medallones, títulos y subtítulos, con jerarquía visual consistente.
- Conservadas las ilustraciones de estilos reutilizados y las fichas gráficas del catálogo.


### 0.3.18 — Arte y fichas visuales
- Cada ficha de catálogo muestra su retrato o icono configurado en la tarjeta, además del retrato ampliado en el detalle.
- Los apartados muestran una ilustración temática contextual (raza, clase, misión, facción, mundo o perfil) cuando el paquete de assets está instalado.
- Añadido marco y acento visual a la selección activa; los estados hover y seleccionado conservan contraste.
- Las imágenes opcionales mantienen 95–100% de opacidad y el fallback usa emblemas propios sin inventar retratos.


### 0.3.19 — Nexus de jugador e inventario AETHERIUM
- La tecla E abre directamente AetheriumInventoryScreen cuando GUI-MOD no está instalado.
- Nueva pantalla basada en el PlayerScreenHandler real: mantiene inventario, crafting, armadura, mano secundaria, arrastrar/soltar, intercambiar objetos y vista 3D del jugador.
- Añadidos paneles laterales, marco y cabecera AETHERIUM; las casillas reales reciben un acabado oscuro con borde dorado.
- Navegación desde el inventario hacia Razas, Clases, Habilidades, Misiones, Facciones, Mundo y Perfil.
- Con GUI-MOD instalado, el registro de rutas delega la pantalla inicial al inventario personalizado.
- No se duplica ni simula el inventario: los objetos siguen siendo los del jugador y el servidor conserva la autoridad.


## Paquete de arte: 30 recursos PNG

Se añadió un catálogo estructurado con 30 recursos planificados, sus rutas exactas, prompts y dimensiones de exportación:

- `docs/ART-PROMPTS-30.md`: prompts individuales y reglas de exportación.
- `src/main/resources/assets/aetherium/textures/gui/asset-catalog-30.json`: manifiesto legible por herramientas con tipo, estilo, ruta y estado de cada recurso.

Distribución: 15 fondos, 10 personajes, 3 decoraciones y 2 láminas de iconos. **Este cambio registra el catálogo; no incluye imágenes PNG generadas.** Los recursos se marcarán como generados solo después de producir y verificar cada archivo.
