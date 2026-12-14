# Shadow Arts

A companion addon for **AHZNB's Naruto Mod** (Minecraft **1.12.2**, Forge **14.23.5.2860**).

Shadow Arts does not replace anything in NarutoMod. It plugs into the mod's own
chakra, jutsu-XP, cooldown and scroll systems.

## Contents

| Item | What it does |
| --- | --- |
| **Kage Scroll** | Carries the addon's jutsu, **Shadow Field** (`INTON`, rank B, 80 chakra). Hold right-click to charge, release to fire a 7-block cone that damages and knocks back everything in it. Damage scales from 10 to 22 with charge. 12 s cooldown. Binds to its first holder. |
| **Chakra Pill** | Restores 300 chakra instantly. |
| **Large Chakra Pill** | Restores 450 chakra, plus 10 s Speed I and 5 s Regeneration I. |
| **Soldier Pill** | Restores 120 chakra, 30 s Haste II and 15 s Resistance I, then 5 s Nausea. |
| **Ichiraku Ramen** | Food, restores 60 chakra and applies NarutoMod's chakra-regeneration potion. |

All five items are craftable. The scroll needs paper, ink sacs, an experience
bottle and an ender pearl. The pills are cheap; the large pill is the expensive one.

## Requirements

- Minecraft **1.12.2**
- Forge **14.23.5.2860** (any 14.23.5.x works)
- **NarutoMod 1.12.2-0.3.x** by AHZNB — the addon declares `required-after:narutomod`
  and will refuse to load without it.

## Compiling

```bash
cd narutoaddon
./gradlew build
# jar lands in build/libs/Shadow Arts-1.0.0.jar
```

Java **8** is required (ForgeGradle 3 + 1.12.2).

The addon compiles against **clean-room API stubs** in `stubs/net/narutomod/`.
Those files declare only the members Shadow Arts uses, and they are stripped
from the output jar (`excludes += ['net/narutomod/**']`). That is why the build
needs no NarutoMod jar and why nothing from AHZNB's mod is redistributed here.
At runtime the real NarutoMod classes are used.

To develop against the real mod instead, drop
`NarutoMod-1.12.2-0.3.1.beta.jar` into `libs/` (it is git-ignored).

## Editing the jutsu

The scroll's jutsu is defined in `ItemKageScroll`:

```java
new JutsuEnum(
    0,              // index
    "shadow_field", // lang key -> entity.shadow_field.name
    'B',            // rank
    0,              // required jutsu XP
    80.0D,          // chakra per cast
    new JutsuShadowField()
)
```

`requiredXP` is `0` on purpose: NarutoMod only awards jutsu XP *after* a
successful cast, so a non-zero requirement would make a fresh scroll unusable.

## Credits

Jutsu framework, chakra system and NarutoMod itself: **AHZNB**.
Shadow Arts code and assets: **aloArse**.
