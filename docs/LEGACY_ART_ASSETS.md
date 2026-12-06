# Legacy art assets

The previous `mod-client-menus_imagenes` repository contained six full-screen menu backgrounds, not a complete set of individual race/class/skill portraits. They are reused here as interface theme artwork:

- `celestial_integrado.png`
- `chino_integrado.png`
- `coreano_integrado.png`
- `demoniaco_integrado.png`
- `europeo_integrado.png`
- `japones_integrado.png`

Their JSON manifests live in `assets/aetherium/menus/estilos/` and retain the original dimensions and `opacity: 255` (100%).

Four large PNG files are stored as Base64 text chunks in `src/main/legacy-assets/chunks/`. The `assembleLegacyMenuAssets` Gradle task reconstructs them under `src/main/resources/assets/aetherium/textures/gui/menus/` before `processResources`, so the final JAR contains ordinary PNG textures.

## Character profile artwork

Race, class and skill portraits are separate from these menu backgrounds. A profile may reference a real client resource using its `image` field in the server catalog. When present, IMAGENES draws it with alpha `0xF2` (95%); transparent pixels may exist outside the subject, but the character itself must remain solid and fully readable. Missing image resources are not replaced with invented portraits.
