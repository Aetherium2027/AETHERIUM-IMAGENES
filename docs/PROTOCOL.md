# Integración con AETHERIUM UI Protocol v2

## Flujo
1. IMAGENES abre la pantalla y solicita el catálogo por categoría.
2. CONTROLGUI-GENERAL lee el catálogo autoritativo de Paper y responde en páginas pequeñas.
3. IMAGENES renderiza tarjetas y fichas con los datos recibidos.
4. El usuario puede solicitar una selección; el servidor responde el resultado y nunca se presupone éxito.

## Canal `aetherium:data`
- Payload de texto UTF-8 codificado como Minecraft String (VarInt de longitud + bytes).
- Cliente → Paper: `catalog.request:<category>:<offset>`, para `races`, `classes` o `skills`.
- Paper → cliente: JSON `catalog.page` con `category`, `offset`, `total`, `done` e `items`.
- El servidor limita cada página a cuatro fichas para respetar el límite de tamaño del payload.
- Cliente → Paper: `catalog.select:<category>:<id>`.
- Paper → cliente: JSON `catalog.result` con `accepted` y `message`.
- El canal usa el mismo identificador en ambas direcciones: `aetherium:data`.

## Fichas
Cada entrada puede incluir `id`, `name`, `description`, `lore`, `image`, `attributes`, `advantages`, `disadvantages`, `abilities`, `requirements` y `evolutions`.

Los valores jugables y el catálogo proceden del servidor. IMAGENES no inventa estadísticas ni opciones cuando faltan datos. El botón de solicitud no concede ni equipa una raza, clase o habilidad: el plugin responde que falta conectar el módulo de progresión.

## Arte heredado
Se reutilizan seis fondos de interfaz del antiguo `mod-client-menus_imagenes`. No son retratos individuales de razas/clases/habilidades. Los retratos se cargan desde el campo `image` solo si el PNG existe en los recursos del cliente.

- Los fondos heredados se muestran al 100%.
- Las imágenes de perfil se dibujan con alfa `0xF2` a `0xFF` (95–100%).
- Los píxeles transparentes solo se permiten fuera de la silueta del personaje.
