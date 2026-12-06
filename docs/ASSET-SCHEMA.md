# Catálogo de assets AETHERIUM

## Estructura

```text
assets/aetherium/ui/
  catalog/categories.json
  catalog/races.json
  catalog/classes.json
  catalog/skills.json
  icons/categories/
  icons/races/
  icons/classes/
  icons/skills/
  portraits/races/
  portraits/classes/
  portraits/skills/
  backgrounds/styles/
  animations/
```

## Identidad y estados

Cada ficha usa un ID estable y tiene nombre, descripción, lore, icono, retrato, preview de modelo jugador Minecraft, requisitos, estadísticas, habilidades/evoluciones y acciones validadas por servidor.

Cada icono original tiene variantes:
- `<id>_normal.png`
- `<id>_hover.png`
- `<id>_selected.png`
- `<id>_locked.png`
- `<id>_disabled.png`

No se permite sustituir el emblema de una raza, clase o habilidad por un objeto vanilla de Minecraft.

## Reglas de imagen

- Arte 3D voxel/RPG fantasy coherente con Minecraft, no ilustración anime plana.
- Retratos: opacidad visible entre 95% y 100% (alpha 242–255); transparencia solo fuera de la silueta o en huecos intencionales.
- Fondos: opacidad 100% por defecto.
- Cada ficha de raza, clase y habilidad necesita retrato individual. Un fondo temático compartido no cuenta como retrato.
- Cada estilo cambia materiales, arquitectura, silueta, iluminación y ornamentos; no se acepta solo un cambio de color.
- Los 15 estilos oficiales están definidos en `STYLE-CATALOG.md`.

## Datos y acciones

El servidor es autoridad de requisitos, estadísticas, permisos, desbloqueos y selección. El cliente representa los datos recibidos y nunca inventa entradas ni confirma una acción antes de recibir `catalog.result`.

Las animaciones declaran atlas, frames, duración y loop. Las pantallas deben mantener navegación, tooltips y áreas de interacción separadas del arte.
