## 0.3.15
- Corrige la navegación de apartados sin catálogo: Misiones, Facciones, Mundo y Perfil ya no vuelven a dibujar la pantalla Inicio.
- Muestra un estado honesto de integración pendiente en lugar de presentar controles ficticios.
- Sincroniza la versión visible del menú con el artefacto 0.3.15.

## 0.3.14
- Evita cuadros de sustitución cuando falta un icono opcional; conserva únicamente el nombre de la evolución.
- Mantiene el renderizado de los 62 iconos recuperados cuando está instalado Aetherium Visual Assets.

## 0.3.13
- Conecta los 62 iconos recuperados de evolución a las fichas de clase, usando los nombres normalizados del catálogo.
- Declara `aetherium_visual_assets` como dependencia opcional de recursos; el menú conserva el texto si no está instalado.
- Actualiza la versión visible y los metadatos a 0.3.13.

# Changelog

## 0.3.12
- Añade estados de botón normal, hover, seleccionado y desactivado al puente compartido PACK y al fallback local.
- Enfoca automáticamente la primera ficha disponible al abrir un catálogo.
- Mantiene desactivada la confirmación hasta sincronizar razas, clases y habilidades completas.
- Bloquea el clic de confirmación mientras el catálogo todavía está sincronizándose.
- Actualiza el rótulo visible de interfaz y versión del mod.

## 0.3.11
- Lee respuestas `skillbar.result` para mostrar errores de enrutamiento enviados por CONTROLGUI.

## 0.3.10
- Corrige el puente de renderizado PACK: un botón dibujado correctamente no activa un segundo dibujo de fallback cuando no está bajo el cursor.
- Sincroniza el rótulo visible de interfaz con la versión 0.3.10.
- Declara PACK y GUI-MOD como integraciones opcionales en los metadatos Fabric.

## 0.3.9
- No consume números si hay una pantalla abierta, no existe jugador o el canal AETHERIUM no está disponible.
- Mantiene el gesto acordado: mantener primero clic izquierdo y después pulsar 1–8.
- Los números solos siguen seleccionando la barra rápida vanilla.

## 0.3.8
- Corrige la documentación del gesto y el contrato del canal de habilidades.
- Sincroniza el mensaje de inicialización con la versión del artefacto.

## 0.3.7
- Intercepta el número después de mantener el clic izquierdo, antes de que vanilla cambie la barra rápida.
- Envía el espacio solicitado por el canal AETHERIUM; Skill-Forge valida el lanzamiento.
- Suprime ataques vanilla repetidos una vez detectada la combinación.
- No requiere GeckoLib.

## 0.3.5
- Registra ocho combinaciones configurables sin asignación predeterminada para los espacios de Skill-Forge.
- Envía solo `skillbar.cast:<slot>` por el canal de datos AETHERIUM.

## 0.3.4
- Conserva la pantalla anterior al abrir IMAGENES desde GUI-MOD.
- ESC y Cerrar regresan al menú anterior.

## 0.3.3
- Lee la respuesta autoritativa `catalog.result` y distingue confirmaciones, rechazos y solicitudes pendientes.

## 0.3.2
- Descarga catálogos por páginas de cuatro fichas y muestra los campos disponibles.

## 0.3.0
- Conecta Razas, Clases y Habilidades con el catálogo del servidor.
- Reutiliza seis fondos heredados; los retratos configurados se dibujan al 95–100% de opacidad.
- No inventa retratos individuales cuando falta el campo `image`.


## 0.3.16
- Retirado el panel lateral «Crónica del viajero» que reducía y obstruía el espacio de los menús.
- Ampliado el panel principal hasta el margen derecho seguro.
- Cierre accesible desde la cabecera y mediante ESC.

 
## 0.3.17
- Decoración de navegación con emblemas y acentos cromáticos por sección.
- Tarjetas de inicio con medallones gráficos y subtítulos informativos.
- Separadores ornamentales en la portada.


## 0.3.18
- Añadidos retratos e iconos a las tarjetas de catálogo.
- Añadidas ilustraciones temáticas por sección con fallback de emblema.
- Reforzados los estados hover y seleccionado con acento lateral y marco.


## 0.3.19
- Primera pantalla funcional de inventario AETHERIUM basada en InventoryScreen/PlayerScreenHandler.
- Conserva las ranuras reales, equipamiento, mano secundaria, crafting, arrastre y modelo 3D del jugador.
- Añade presentación gráfica AETHERIUM y navegación a las secciones del Nexus.
- La tecla E abre el inventario personalizado también en instalaciones sin GUI-MOD.
