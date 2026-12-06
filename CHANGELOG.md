# Changelog

## 0.3.7
- Corrects the skill gesture order: hold left mouse first, then press a number (1–8).
- Intercepts the number-key event before vanilla hotbar selection, so the held weapon/tool remains selected.
- Sends the requested slot through the existing AETHERIUM data channel; server-side Skill-Forge validates the cast.
- Suppresses repeated vanilla attacks after the skill combo is detected while the left mouse remains held.
- Removes the old number-first gesture.


- Replaces immediate 1–8 skill hotkeys with hold-number + left-click casting (e.g. 4 + left-click casts slot 4).
- Intercepts the vanilla left-click attack only when a number key is held; normal left-click behavior remains unchanged otherwise.
- Restores the previously selected hotbar slot while a number key is held, so the skill gesture does not leave the vanilla hotbar switched.
- A quick number tap still selects the normal vanilla hotbar slot.
- Adds a client mixin for the attack interception; no GeckoLib dependency.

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

## 0.3.1
- Corrige la integración de solicitudes de catálogo y resultados de selección.
- Mantiene los datos del catálogo bajo autoridad del servidor.
- Las fichas muestran atributos, ventajas, desventajas, habilidades, requisitos y evoluciones.
- La solicitud de selección recibe una respuesta explícita del servidor; no confirma una elección de juego todavía no conectada.

## 0.3.0
- Conecta las fichas de Razas, Clases y Habilidades con el catálogo autoritativo del servidor por `aetherium:data`.
- Muestra datos reales de descripción, historia, atributos, ventajas, desventajas, habilidades, requisitos y evoluciones.
- Añade solicitud de selección validada por el servidor; no simula una selección de juego si falta el módulo de progresión.
- Reutiliza las seis ilustraciones de interfaz del antiguo `mod-client-menus_imagenes`.
- Las ilustraciones de perfil se dibujan con alfa mínimo `0xF2` (95%); los fondos heredados se muestran al 100%.
- No inventa retratos individuales cuando el campo `image` no está configurado.
