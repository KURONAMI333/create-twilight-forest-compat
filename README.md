# Create & Twilight Forest Compat

Twilight Forest's drying recipes (`twilightforest:drying`) become a Create fan processing
type, "Bulk Drying". Put a lit **Twilight Campfire** in front of an encased fan and the
fan dries whatever Twilight Forest would dry in its own smeltery: kelp into dried kelp,
wet sponge into sponge, mud into clay, saplings into dead bushes, raw meat into jerky,
and live coral into dead coral.

Requires Create 6.x and Twilight Forest 4.x on Minecraft 1.21.1 / NeoForge.
Bugs and questions: [@kuronami333 on X](https://x.com/kuronami333), or the comment
section of the CurseForge page.

## Bulk drying

The 35 drying recipes are read from the recipe manager at runtime, so recipe packs and
other addons that add or remove drying recipes take effect without touching this mod.

| Input | Output | Recipes |
|---|---|---|
| `minecraft:kelp` | `minecraft:dried_kelp` | 1 |
| `minecraft:wet_sponge` | `minecraft:sponge` | 1 |
| `minecraft:mud` | `minecraft:clay` | 1 |
| `#minecraft:saplings` | `minecraft:dead_bush` | 1 |
| Raw meat and fish, including `minecraft:rotten_flesh` | Twilight Forest jerky | 12 |
| `minecraft:slime_ball`, `twilightforest:maze_slime_ball` | `twilightforest:gelatinous_slime_ball` | 2 |
| `minecraft:bread` | `twilightforest:stale_bread` | 1 |
| `twilightforest:treated_leather` | `twilightforest:tanned_leather` | 1 |
| Live coral (block, fan and plant forms) | Dead coral | 15 |

`filter_time` is Twilight Forest's own drying time; Create fans have no per-recipe
duration, so it is not used.

## Twilight Campfire

The catalyst (block id `create_twilight_forest_compat:torchberry_campfire`) is a campfire-shaped block that only enables the drying fan type while it
is lit. It does not cook food or produce smoke.

- Placed lit. Water extinguishes it and stops the drying; flint and steel or a
  fire charge lights it again. Its tool interactions follow vanilla campfires: a lit
  campfire does not consume flint and steel or a fire charge, and a shovel douses it.
- Crafted like a vanilla campfire with a torchberry in place of the coal: 3 sticks, 3 logs (`#minecraft:logs`) and 1 `twilightforest:torchberries`.
- Vanilla campfire collision shape (7/16 high), light level 15, campfire fire damage.
- The flame is torchberry cream with green edges, and the logs are Twilight Forest canopy
  bark (black with white spots). The block shape is the vanilla campfire. The textures are
  exposed through the `fire`, `log` and `lit_log` texture keys, so a resource pack can swap them.

The campfire is not part of `minecraft:campfires` or Create's smoking catalyst tags; it
uses its own `create_twilight_forest_compat:fan_processing_catalysts/drying` tag, and is
added to `create:fan_transparent` so the block shape does not stop the air stream.

## JEI

A "Bulk Drying" category lists every drying recipe the game currently has, plus the
campfire as its catalyst.

## Build

```bash
_tools/gw mod-145-create-twilight-forest-compat build   # from the minecraft-mod-dev root
```

Output: `build/libs/create_twilight_forest_compat-0.1.0.jar`.

## License

[All Rights Reserved](LICENSE) — modpack inclusion welcome, no credit required.
Create is made by simibubi and contributors; Twilight Forest is made by Benimatic and
contributors.
