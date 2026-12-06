# Integración con AETHERIUM UI Protocol v1

Consumir el protocolo definido por CONTROLGUI-GENERAL.

Flujo: recibir menu.open, resolver ID, cargar JSON y PNG, solicitar datos dinámicos, renderizar, enviar menu.action y mostrar menu.result. Nunca asumir que una acción tuvo éxito sin respuesta del servidor.

IDs: aetherium:player/races, aetherium:profile/race/elf, aetherium:profile/class/swordsman.

Las fichas pueden incluir nombre, descripción, lore, atributos, requisitos, habilidades, evoluciones y recurso visual. Valores jugables proceden del servidor; el cliente aporta arte y presentación.

Recursos: PNG para ilustraciones, emblemas y fondos; JSON para layouts, IDs, etiquetas, rutas y comportamiento visual. Animaciones declarativas y acotadas.