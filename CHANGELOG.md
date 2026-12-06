# Changelog

## 0.3.5
- Registers eight configurable, unbound-by-default client keybindings for Skill-Forge slots 1–8.
- Sends only `skillbar.cast:<slot>` over the existing AETHERIUM data channel; server-side CONTROLGUI and Skill-Forge validate the slot and skill.
- Hotkeys are active only while no screen is open and can be assigned in Minecraft Controls.

## 0.3.4
- Conserva la pantalla anterior al abrir IMAGENES desde GUI-MOD.
- ESC y el botón Cerrar regresan al menú anterior en lugar de expulsar al jugador directamente al juego.
- Mantiene constructores anteriores para apertura independiente.

## 0.3.3
- Lee el booleano `accepted` de `catalog.result` enviado por CONTROLGUI.
- Distingue visualmente las elecciones confirmadas (verde), rechazadas (rojo) y pendientes (tono neutro).
- Mantiene el mensaje del servidor como fuente de verdad; no muestra éxito antes de recibir confirmación.

## 0.3.2
- Descarga el catálogo del servidor por páginas de cuatro fichas para respetar el límite del payload.
- Acumula todas las páginas de Razas, Clases y Habilidades antes de marcar la sincronización como completa.
- Muestra todos los campos disponibles y solicita la selección al servidor sin fingir que se aplicó.

# Changelog

## 0.3.1
- Corrige la integración de solicitudes de catálogo y resultados de selección.
- Mantiene los datos del catálogo bajo autoridad del servidor.
- Las fichas muestran atributos, ventajas, desventajas, habilidades, requisitos y evoluciones.
- La solicitud de selección recibe una respuesta explícita del servidor; no confirma una elección de juego todavía no conectada.

# Changelog

## 0.3.0
- Conecta las fichas de Razas, Clases y Habilidades con el catálogo autoritativo del servidor por `aetherium:data`.
- Muestra datos reales de descripción, historia, atributos, ventajas, desventajas, habilidades, requisitos y evoluciones.
- Añade solicitud de selección validada por el servidor; no simula una selección de juego si falta el módulo de progresión.
- Reutiliza las seis ilustraciones de interfaz del antiguo `mod-client-menus_imagenes`.
- Las ilustraciones de perfil se dibujan con alfa mínimo `0xF2` (95%); los fondos heredados se muestran al 100%.
- No inventa retratos individuales cuando el campo `image` no está configurado.

# Changelog

## 0.1.0
- Base Fabric para Minecraft 1.21.4 y Java 21.
- Primera pantalla AETHERIUM a pantalla completa.
- Navegación lateral y botones gráficos dibujados por el mod.
- Catálogos iniciales de razas/clases/habilidades con selección visual.
- Atajo A+E para abrir y ESC para cerrar.

## 0.1.1
- The A+E shortcut now yields to AETHERIUM-GUI-MOD when installed.
- Retained the standalone shortcut as a fallback when the integrator is absent.

## 0.1.2
- Added an optional reflection bridge to use AETHERIUM-PACK's shared panel and button renderer.
- Kept local drawing fallback so IMAGENES still runs when PACK is absent.

## 0.2.0
- Added typed `aetherium:data` payloads for client catalog requests and Paper responses.
- Added a server-fed catalog cache for races, classes and skills.
- Removed the design assumption that local placeholder entries are real game data.
- Imported two legacy menu backgrounds (Korean and European styles) with their original 100% opacity manifests.
- Profile artwork must be drawn at 95–100% opacity; no translucent character art.


## 0.2.1
- Imported all six legacy menu-background textures and their original style manifests from the previous IMAGENES project.
- Added a Gradle asset assembly task for the large legacy PNG files, avoiding binary corruption in repository transfers.
- Preserved the original manifest opacity value of 255/255 (100%).


## 0.2.2
- Fixed legacy Base64 texture reconstruction to accept the original wrapped Base64 lines.
- Corrected the six imported style preview dimensions from their source manifests.


## 0.2.3
- Declared the legacy asset assembly dependency for both the runtime resources JAR and the sources JAR, fixing Gradle task validation.
