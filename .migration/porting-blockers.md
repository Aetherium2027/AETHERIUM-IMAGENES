# Bloqueos de migración — Minecraft 26.4.1 / Java 25

La configuración de Gradle, Fabric Loom, Fabric Loader, Fabric API y las dependencias de Java 25 ya apunta a 26.4.1. La conversión automática de nombres Yarn a nombres Mojang también terminó.

**No está listo para instalar ni fusionar.** La compilación detectó errores de API en el código cliente heredado de 1.21.4. No se deben ocultar desactivando clases ni eliminando funciones.

Pendientes detectados por CI:

- Reemplazar el antiguo renderizado `GuiGraphics` / `RenderType` por el sistema de extracción de GUI de 26.4.1 (`GuiGraphicsExtractor` y pipelines actuales).
- Adaptar el ciclo de pantallas: el acceso antiguo `Minecraft.currentScreen` / `setScreen` ya no compila; usar el gestor de pantallas de `Minecraft.gui`.
- Migrar eventos de teclado y ratón a `KeyEvent` y `MouseButtonEvent`.
- Actualizar registro de teclas, GLFW/input y acceso a ventana.
- Actualizar los tipos de identificador y registro de payloads de red.
- Revisar las clases que extienden `InventoryScreen` y `Screen`, sus métodos de renderizado, clic y teclado.
- Volver a compilar y probar el menú, inventario, navegación, atajos y habilidades en cliente real.

La última CI de esta rama falló en compilación con 79 errores, principalmente por cambios de API gráfica, input y networking. Mantener esta rama separada de `main` hasta completar el port y obtener CI verde.
