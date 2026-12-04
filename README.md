# ZeiyoCraft Revamped — unofficial Forge 1.20.1 alpha source port

**Not a compiled mod.** This package is an initial source migration based on ShipHeatRook/ZeiyoCraft-Revamped, commit `dbef41a811b82b4915ed3357e21c999a7260052f`. It targets Minecraft 1.20.1, Forge 47.4.0, Java 17 and official mappings. The preceding 0.1.0 build and local texture fix were compiled and tested by the user. This 0.1.1 package has not itself been compiled or launched. Do not install the ZIP into the mods folder.

## 0.1.1 changes

- Fold in the user-tested singular texture directories and model references.
- Add a shapeless recipe: one ZeiyoCraft Pipe + one ZeiyoCraft Hemp = one Pipe with Hemp. No HempFarmer integration or Java gameplay changes.

## Migration coverage

- All 68 upstream block IDs and 130 standalone item IDs (including all 36 armor pieces); 198 item registry entries including block items. IDs retain upstream spellings, including the inconsistent tomato-stage spelling.
- 139 original recipes plus one shapeless hemp pipe recipe, original texture files, four language files, models, and three advancements. Moved the upstream `models/items` directory to the required `models/item` location; created missing sapphire block and war axe item models from existing assets. Fixed the mismatched mature tomato loot-table ID. Added missing simple block loot tables and upgraded advancement and loot predicates.
- Tool stats and armor stats taken directly from original Java classes; six gemstone armor set bonuses; food/drink effects, returned containers, pepper brewing, grass seed drops and gem XP events.
- Five crops, 32 separate stage block IDs, bone meal growth/harvesting, and two seven-stage cakes. One shared implementation per type replaces the MCreator-generated boilerplate.
- Nine ore definitions using configured/placed features and Forge biome modifiers. Original vein sizes, attempts per chunk, absolute vertical ranges and target blocks retained. Removed biomes mapped to modern equivalents; dimension gating now follows biome sets. This is not identical for custom dimensions that reuse vanilla biomes or across modern terrain generation.
- Retained custom copper and amethyst items/ores rather than converting them to vanilla equivalents; added vanilla copper to the existing Forge copper ingot tag. Recipes continue to use upstream IDs. No chair or locking system added (not in the provided Revamped source).
- One dedicated creative tab, with internal crop and partly eaten cake blocks hidden from it. This replaces the original separate vanilla item groups.

## Known limitations and decisions

- **The 0.1.1 package itself has not been compiled or runtime tested.** The environment has Java 21, no Gradle and cannot resolve Forge Maven. The Java 17 syntax parser is not a substitute for Forge API type checking.
- The old crop tile entities had zero inventory slots. They were omitted; the crop blocks use normal block states and loot. This is not a legacy-save migration tool. Do not open existing 1.16.5 saves with this alpha.
- Bone meal now uses the standard vanilla bonemeal path. Harvesting mature plants with bone meal follows the original reset/drop intent. Farmland support, consumption handling and crop update timing have been normalized; exact original client-side quirks and the old explosion callback (which could produce hemp from immature or unrelated crops) are not reproduced. Verify crop balance and cake interactions in game.
- Legacy gem XP award now uses Forge's break-event XP rather than spawning an orb directly; silk touch/harvest edge cases may differ. Missing loot tables now use standard explosion survival behavior.
- Original ore drops and recipes are preserved, including no added deepslate ore variants. Biome mapping and generation rates require testing in a new world.
- Original GPL-3.0 LICENSE is included; upstream mods.toml says Academic Free License v3.0. The conflict has not been resolved. Treat this as a private development build until provenance/licensing is confirmed for redistribution. Original credits retained.

## Smoke tests after successful build

Use a disposable Creative world and check the ZeiyoCraft tab, all textures, tool durability/repair, armor visuals and full-set effects. Plant each seed on farmland, grow and harvest with bonemeal, break mature crops, place and consume cakes, craft every recipe category, drink from mugs, and brew the pepper potion. Test ore generation in a newly generated Overworld, Nether and End, then a dedicated server. Check logs for missing models, failed datapack validation and registry errors. Do not install on an existing production world until tested.

Upstream: https://github.com/ShipHeatRook/ZeiyoCraft-Revamped
Forge development documentation: https://docs.minecraftforge.net/en/1.20.1/gettingstarted/
