# Catálogo de assets AETHERIUM

Estructura propuesta:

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
  animations/
```

Cada ficha usa un ID estable, nombre, descripción, lore, icono, retrato, preview de modelo jugador Minecraft, requisitos, estadísticas, habilidades, evoluciones y acciones validadas por servidor. Cada icono puede declarar estados normal, hover, selected, locked y disabled. Las animaciones declaran atlas, frames, duración y loop.

Ejemplos iniciales: `aetherium:races/elf`, `aetherium:classes/swordsman`, `aetherium:skills/divine_flame`.
