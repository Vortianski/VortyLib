# VortyLib

A lightweight Minecraft library mod providing shared functionality for mods developed by **Vortianski**.

VortyLib bundles common rendering, block, item, GUI, and text utilities so downstream mods can reuse them instead of reimplementing the same functionality. It focuses on custom render types, Iris shader compatibility, and reusable building blocks.

---

## Features

### Rendering
- **Custom RenderTypes with core shaders** - build render types backed by Minecraft's core shader system.
- **Iris Shaders support for custom RenderTypes** - improves compatibility between custom render types and Iris-based shader rendering.
- **Custom Font** - renders text without the usual culling issues.

### Blocks
- **SeatBlock** - a seat block with expandable settings.
- **ThreeAxisRotatedBlock** - supports three independent rotation properties (yaw, pitch, and roll), ideal for custom blockstate definitions.
- **Z-axis blockstate rotation** - a special blockstate definition that adds Z-axis rotation support for models.
- **ItemDisplayBlockEntity** - holds a single item stack, suited for pedestals, display cases, and similar blocks.

### Items
- **AdvancedItemOptions** - an interface for extending item behavior with:
    - Expandable tooltips that open a secondary screen after holding a key combination.
    - The ability to disable the default item cooldown overlay.
- **Inlined Creative Tab item groups** - simplifies defining and organizing item groups within a creative tab.

### GUI and Configuration
- **Simple config screen integration** - makes it easier to implement a configuration screen for a mod.
- **Config Multi-Screen** - utilities for organizing configuration options across multiple screens.
- **Mod List Screen** - a reusable mod-list screen.

### Text
- **Additional component text styles** - provides extra styles and effects for Minecraft text components.
- **Floating text** - allows rendering floating components in the world

---

## Planned Features

- Improve compatibility with Iris Shaders (Type: LONG-TERM)

---

## Compatibility

| Mod | Purpose |
| --- | --- |
| [Iris Shaders](https://irisshaders.dev/) | Enables shader-compatible custom render types. |
| [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) | Additional utilities |
| [EMI](https://www.curseforge.com/minecraft/mc-mods/emi) | Items registered in ExpandableCreativeModeTab will appear in EMI instead of being ignored |

All compatibilities listed here are optional. You don't need to install them for VortyLib to function normally

---

## Contact

- **Telegram:** [@vortianskii](https://t.me/vortianskii)
- **Discord:** `@vortyyy`
