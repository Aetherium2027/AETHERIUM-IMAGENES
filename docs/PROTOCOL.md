# Integración con AETHERIUM UI Protocol v2

## Flujo
1. GUI-MOD abre la ruta estable solicitada por Paper.
2. IMAGENES solicita el catálogo autoritativo de la categoría visible.
3. CONTROLGUI lee `plugins/AetheriumControlGUI/catalog.yml` y responde en páginas pequeñas.
4. IMAGENES renderiza fichas y envía solicitudes; el servidor responde el resultado real.

## Canal `aetherium:data`
- Texto UTF-8 codificado como Minecraft String (VarInt de longitud + bytes).
- Cliente → Paper: `catalog.request:<category>:<offset>` para `races`, `classes` o `skills`.
- Paper → cliente: JSON `catalog.page` con `category`, `offset`, `total`, `done` e `items`.
- El servidor limita cada página a cuatro fichas.
- Cliente → Paper: `catalog.select:<category>:<id>`.
- Paper → cliente: JSON `catalog.result` con `accepted` y `message`.
- Paper → cliente: JSON `skillbar.result` con `accepted:false` y `message` cuando CONTROLGUI no puede enrutar un lanzamiento. No se envía confirmación de éxito; Skill-Forge informa el resultado real.
- Cliente → Paper: `skillbar.cast:<slot>` con un único espacio de `1` a `8`.
- CONTROLGUI enruta el lanzamiento al comando validado `/skillbar cast <slot>` de Skill-Forge. El cliente nunca envía IDs de habilidad, coste, enfriamiento ni resultado de validación.

## Fichas y autoridad
Cada entrada puede incluir `id`, `name`, `description`, `lore`, `image`, `attributes`, `advantages`, `disadvantages`, `abilities`, `requirements` y `evolutions`.

Los datos de catálogo y progresión proceden del servidor. CONTROLGUI conecta razas/clases con Core API y habilidades con el servicio de Skill-Forge. Una selección solo se presenta como aceptada tras recibir `catalog.result`.

## Arte heredado
Los seis fondos reutilizados del antiguo `mod-client-menus_imagenes` no son retratos individuales. Los retratos se cargan desde el campo `image` solo si el PNG existe en recursos.

- Fondos heredados: 100% de opacidad.
- Imágenes de perfil: alfa `0xF2` a `0xFF` (95–100%).
- Transparencia permitida fuera de la silueta, no sobre el personaje.
