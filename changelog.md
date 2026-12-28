| **Legends**                                                                                                                       |
|-----------------------------------------------------------------------------------------------------------------------------------|
| - **(C)**: FORGE & FABRIC                                                                                                         |
| - **(FB)**: FABRIC                                                                                                                |
| - **(FG)**: FORGE                                                                                                                 |
| - **(IT)**: Included Texture - added the ResourceLocation of the missing textures required for blocks or generating a new texture |
| - **(TEX)**: hand-made textures to improve the way a block looks                                                                  |
| - **(COMPAT)**: Create an exception for a compat mod. EveryCompat won't include the Supported Mod and the Wood Mod                |
| - **(INCLUDED)**: The block is not generated because a Wood Mod already has the same block as the supported mod will be generated |
| - **(EXCLUDED)**: The block is generated BUT it shouldn't be generated for a reason                                               |
| - **(UDBT)**: Undetected BlockTypes will be manually added                                                                        |
|                                                                                                                                   |

---
## v2.9.33

### CHANGES:
- **Every Compat** (C):
  - Improved texture-generation
  - Added 2 new configs to `everycomp-client` side for which BlockTypes shouldn't have animated texture generated.

---

## v2.9.32

### CHANGES:
- **Every Compat** (C): Added new methods
- **Rechiseled** (C): Changed texture generation to add normal textures instead of animated textures

### LANG:
- **EN_US**: Added curved_gate's lang from **Macaw's Fences & Walls** - [#1382](https://github.com/MehVahdJukaar/WoodGood/issues/1382)

### REMOVED:
- **Timber Frames** (FG): No longer needed. Use **Timber-Frames v3.0.0**, it will support variant WoodTypes

---

## v2.9.31

### CHANGES
- **Every Compat** (COMPAT): Added [More Beautiful Torches: Biomes O' Plenty](https://www.curseforge.com/minecraft/mc-mods/more-beautiful-torches-biomes-o-plenty)
- **More Beautiful Torches** (C): Updated to support `v3.1.1` and the older version is no longer supported because of the major change in `v3.1.0+`
- **Macaw's Fences & Walls** (C): Added curved_gate & Updated other blocks' tags - [#1368](https://github.com/MehVahdJukaar/WoodGood/issues/1368)

### REMOVED:
- **Variant Vanilla Block (C)**: no longer in **Every Compat** & is now built-in

---

## v2.9.30

### FIXES:
- **Every Compat** (C): Finally fixed The Blocks with Point-Of-Interest (POI) not working properly - [#900](https://github.com/MehVahdJukaar/WoodGood/issues/900) & [#1043](https://github.com/MehVahdJukaar/WoodGood/issues/1043)
  - AFFECTED MODS: **Friends And Foes** & **Variant Vanilla Blocks**
- **Chipped** (INCLUDED): minecraft:crimson & minecraft:warped for GLASS and GLASS_PANE - REASON: **Chipped** are missing the blocks for 2 woodTypes - [#1275](https://github.com/MehVahdJukaar/WoodGood/issues/1275)
- **Storage Drawers** (C): Fixed a crash with `java.lang.NoSuchMethodError` - [#1357](https://github.com/MehVahdJukaar/WoodGood/issues/1357)

---

## v2.9.29

### CHANGES:
- **Regions Unexplored** (C): Added CUTOUT renderType to SHRUB and BRANCH
- **Storage Drawers**
  - Fixed DRAWERS' front not showing the empty slot when drawer is detached - [#1033](https://github.com/MehVahdJukaar/WoodGood/issues/1033)
  - Improved texture generation for all of the blocks
- **Every Compat** (C): Fixed a rare case with **Quark** & **Spawn** where hedges' files wasn't generated due to incorrect resourcelocation for date_leaves' texture which was `#side` - [#1348](https://github.com/MehVahdJukaar/WoodGood/issues/1348)
- **New Shutter** (INCLUDED): **Regions Unexplored**'s 4 WoodType: WISTERIA, WILLOW, MAPLE, CYPRESS
  - REASON: The mod has a built-in support for other Wood mod with 4 similar name of WoodTypes that caused **Shutter** with **Regions Unexplored** to not generated
- **Vanilla Backport** (C): Included supported-mods' shelf for PALE_OAK and POPLAR - [#1352](https://github.com/MehVahdJukaar/WoodGood/issues/1352)

---

## v2.9.28

### CHANGES
- **Farmer's Delight** (C): Updated the cutting/salvaging recipes to include recipes for BambooType (partially backported from 1.21)

### FIXES: 
- **Every Compat** (C): Fixed a rare case with **Quark** & **Spawn** where hedges' files wasn't generated due to incorrect resourcelocation for date_leaves' texture which was `#side` - [#1348](https://github.com/MehVahdJukaar/WoodGood/issues/1348)
- **Woodworks** (NF): Closet's missing textures - [#1337](https://github.com/MehVahdJukaar/WoodGood/issues/1337)
- **Farmer's Delight** (C): Fixed a rare case where salvaging recipe don't work due to error parsing

### ADDED:
- **Resonant End** (IT): Added the ResourceLocation of 2 leaves' correct texture - [#1328](https://github.com/MehVahdJukaar/WoodGood/issues/1328) 

---

## v2.9.27

### CHANGES:
- **MrCrayFish's Furniture (CFM)** & **Nopsiphus' Furniture (NFM)** - [#1324](https://github.com/MehVahdJukaar/WoodGood/issues/1324)
  - **CFM**: will be only supported if the version is 7.0.0-pre36
  - **NFM**: will be only supported if the version is 2026.01.30 or older
  - REASON: newer version of **NFM** included **CFM**. You can think this as 2 mod into 1 mod (**NFM**).
  - EveryCompat's **module for CFM & NFM** is nwo built-in via **NFM**
- **Luminous Nether** (IT): Removed `withered` & `mushroom`'s ResourceLocation. They no longer need (IT) - [#1335](https://github.com/MehVahdJukaar/WoodGood/issues/1335) 

---

## v2.9.26

### FIXED:
- **Every Compat** (C): Cleaned some codes in few modules
- **Macaw's Bridges** (C): Crash on startup - [#1321](https://github.com/MehVahdJukaar/WoodGood/issues/1321)

---

## v2.9.25

### CHANGES:
- **Every Compat** (C):
  - en_us (LANG) for **Rechiseled**, **Macaw's Windows**' CURTAIN_ROD, **Twilight Forest**'s dry_racking, hollow_log for WoodType (StemType) - Backported from 1.21.1
  - **Architect's Palette** (INCLUDED): BOARDS with **Windswept** - Requested by @derp_gamer22
  - Improved Texture Generation for Chests: Corrected Chests' texture from being too dark - [#1313](https://github.com/MehVahdJukaar/WoodGood/issues/1313)
- **MrCrayFish's Refurbished Furniture** (C): Set some blocks to not have an animated texture - [#1304](https://github.com/MehVahdJukaar/WoodGood/issues/1304)
- **Regions Unexplored** (TEX): Improved the custom texture generation using `brimwood_planks` - this is related to above, please see **Refurbished Furniture**'s issue for more detail
- **Timber Frames** (LIMITED): Is disabled from v3.0.0 onward and only support older version from v2.0.0 to v2.9.9 - [#1317](https://github.com/MehVahdJukaar/WoodGood/issues/1317)
- **Chipped** (C): Improved `POLISHED_OAK_PLANKS`' texture generation to have a better looks - [#1120](https://github.com/MehVahdJukaar/WoodGood/issues/1120)

### ADDED:
- **Macaw's Windows** (C): Added new block `CURTAIN_ROD`
- **Woodworks** (FG): Added `CLOSET` & `TRAPPED_CLOSET` for BambooLike WoodTypes.
  - NOTE: These WoodType that aren't BambooType will use `CHEST` & `TRAPPED_CHEST`

### REMOVED:
- **Every Compat** (C): ENABLE_FRAMED_BLOCKS_BLACKLIST is no longer needed. Use `everycomp-hazardous.toml` as an alternative

### NEW:
- **Rechiseled** (C)

---

## v2.9.24

### FIXES:
- **Every Compat** (C): Improved/Tweaked the texture generation for **Chipped** (Backported from 1.21) - [#1270](https://github.com/MehVahdJukaar/WoodGood/issues/1270)
  
### CHANGES:
- **Woodworks** (NF): Tweaked the recipe generation to use Bamboo Recipes only for WoodType that are Bamboo-like

---

## v2.9.23

### CHANGES:
- **Macaw's Paths & Pavings** (FB): Removed the temp fix for Creative-Tab's ID since **Macaw's Path (FABRIC)**'s ID for creative_tab is fixed in v1.1.2 

### FIXES:
- **Boatload** (NF): Fixed the placed LARGE_BOAT's missing textures - [#1269](https://github.com/MehVahdJukaar/WoodGood/issues/1269)

---

## v2.9.22

### CHANGES:
- **Every Compat** (C): Clean out some old codes that are no longer needed - Due to Boatloads' new texture generation from `v2.9.21`
- **Farmer's Delight** (C): Updated the recipe generation for the new recipe system since FABRIC-v3.3.0+ or NEOFORGE-v1.3.0+ - [#1257](https://github.com/MehVahdJukaar/WoodGood/issues/1257)

---

## v2.9.21

### CHANGES:
- **Farmer's Delight** 
  - (TEX): Updated CABINETS' textures with **Quark** - @derp_gamer22 via Discord
- **Every Compat** (C): 
  - Improved the Duplication System & Added a few exception for blocks that should be included or excluded (Backported from 1.21.1) 
  - Improved Logging in latest.log for how many Only-Items are registered along with how many blocks are registered 
- **BoatLoad** (NF): Improved the texture generation for boats
- **Woodworks** (NF): Added a missing tag to CHISELED_BOOKSHELVES

### ADDED:
- **Every Compat** - Backported from 1.21.1 
  - (C): Added tag, `#c:ladders` to all of supported mods' LADDERS - [#1246](https://github.com/MehVahdJukaar/WoodGood/issues/1246)
  - (IT): Corrected the ResourceLocation for the following WoodTypes from:
    - **Alex's Caves** - thornwood_log & stripped_thornwood_log
    - **More Sniffer Flowers** - vivicus_log
    - **Tech Reborn** - rubber_log
    - **\[Let's Do] Meadow** - alpine_birch_leaves
    - **Nature's Spirit** - joshua_log & stripped_joshua_log

---

## v2.9.20

### CHANGES: 
- **Every Compat** (EXCLUDED): **The Twilight Forest's mangrove** with **The Twilight Forest's hollow_log** - Updated the code to prevent the duplicated block
- **Building But Better** (C): Updated to support `v2.0pre4` - [BBB#76](https://github.com/starfish-studios/Building-But-Better/issues/78)

### DISABLED:
- **Workshop For Handsome Adventurer** - At DEV's request & it's not 100% compatible with **EveryCompat**

---

## v2.9.19

### FIXES:
- **Macaw's Doors** (FB): Fixed the outdated ResourceLocation for Creative Tab.
  - NEOFORGE is fine as is.

### ADDS: 
- **Every Compat** (C): Added a new config in `everycomp-hazardous.toml` with ENABLE_FRAMED_BLOCKS_BLACKLIST
- **The Twilight Forest** (F): Added the missing tags to all blocks

---

## v2.9.18

### CHANGES: 
- **Feywild** (IT): Removed the entries for all of logs' ResourceLocation for textures as it's no longer needed
- **Every Compat**
  - (EXCLUDED): Excluded some blocks from supported mods if **Framed Blocks** is installed
  - (OTHERS): Backported some codes from 1.21.1

### FIXES
- **Chipped** (C): Fixed the manual texture generation from failing to generate textures for blocks with **Productive Trees** - [#1995](https://github.com/MehVahdJukaar/WoodGood/issues/1995)

---

## v2.9.17

### UPDATED: 
- **Every Compat** (C): Backported a feature from 1.21 that ensure the Blockstate files get modified and pointing at the correct model files for the blocks - [#1177](https://github.com/MehVahdJukaar/WoodGood/issues/1177)
  - Related to **Copper Age Backport**

---

## v2.9.16

### UPDATED:
- **Farmer's Delight**: Updated cabinet's textures with **Darker Depths**  - @Derp via Discord
- **LANG**: Updated JA_JP by @HayaKoh-WeldyAlin - [#1169](https://github.com/MehVahdJukaar/WoodGood/pull/1169)
- **Every Compat** (C): Improved error loggings further
  - _previous changelog (v2.9.15):_ Improved some error loggings to make the debugging a unique crash much easier and clearer
  - Fixed a bug in recipe generation that broke planks' recipe (from log to planks), this is related to **Building But Better** - [#1103](https://github.com/MehVahdJukaar/WoodGood/issues/1103)

### NEW:
- **Copper Age Backport** (C)

---

## v2.9.15

### UPDATED: 
- **Macaw's Stairs** (C): Remove an error log in latest.log where loot_table for oak_balcony cannot be found (Backported from 1.21.1)
- **Chipped** (C): Fixed crash with **Productive Trees**
- **Every Compat** (C):
  - Fixed an error log from latest.log with **F-ing Load My Tags** (Backported fixes from 1.21.1)  
  - Improved some error loggings to make the debugging a unique crash much easier and clearer

---

## v2.9.14

### UPDATED: 
- **Every Compat** (C): Improved the logic for Item Tags & Fixed an error log in latest.log with **F-ing Loading My Tags** - [#1155](https://github.com/MehVahdJukaar/WoodGood/issues/1155) 
- **Mosaic Carpentry** (F): Updated to support v1.3+

---

## v2.9.13

Merry Christmas! - Xel'Bayria

### UPDATED: 
- **Every Compat** (C): Added a new config, GENERATE_BLOCKTYPE_TAGS in `everycomp-common.toml`
    - NOTE: what it does is Generate a tag containing every blocktype with its children. It's Useful for datapack makers and Iris since 1.8 that can use tags for shaders
    - it's on by default
    - Added a Christmas texture to All of Woodworks' chests from Dec 24th to 26th - [#1150](https://github.com/MehVahdJukaar/WoodGood/issues/1150)
- **LANG** (ja_jp): 
  - Implemented the latest en_us's update, organized the content, & Corrected incorrect translation for handcrafted.pillar_trim - @HayaKoh-WeldyAlin & [PR#1134](https://github.com/MehVahdJukaar/WoodGood/pull/1134)
  - Added support for Chipped -  @HayaKoh-WeldyAlin - [PR#1138](https://github.com/MehVahdJukaar/WoodGood/issues/1138)
- **Quark** (F): Fixed the missing hedge for **Oh The Biomes We've Gone**'s palo_verde 
- **Building But Better 2.0pre3** (C): Fixed the missing textures for other blocks when `bbb:balustrade` is blacklisted - [#1144](https://github.com/MehVahdJukaar/WoodGood/issues/1144)
- **Macaw's Furniture** (C): Updated glass_table (require end_table) & covered_desk (require stripped_log) - [#1142](https://github.com/MehVahdJukaar/WoodGood/issues/1142)
  - NOTE: **Moonlight lib v2.16.17** - Added `powdery`'s missing stripped_log from **My Nether's Delight**
- **Chipped** (INCLUDED): 
  - Vanilla WoodTypes except OAK - [#1136](https://github.com/MehVahdJukaar/WoodGood/issues/1136)
  - Supported 11 new Blocks for LeavesType

---

## v2.9.12

### UPDATED: 
- **Macaw's Furniture** (C): Corrected the LANG for `kitchen_sink` & `stripped_kitchen_sink`
- **Every Compat** (C): Added a new config, NO_MOD_CREATIVE_TAB in `everycomp-common.toml` - [#1113](https://github.com/MehVahdJukaar/WoodGood/issues/1113)
  - NOTE: what it does is not adding items to Mod's own tab in Creative Mode if NO_MOD_CREATIVE_TAB is set to `true`
- **Macaw's Furniture** (C): Added `oak_kitchen_sink`
- **Quark** (C): Fixed the missing recipe, `vertical_slab_revert` as it was a recipe generation failure that somehow caused missing slab's recipe - [#1110](https://github.com/MehVahdJukaar/WoodGood/issues/1110)
  - Possibly related issue: [#1103](https://github.com/MehVahdJukaar/WoodGood/issues/1103) - missing recipes from logs to planks

---

## v2.9.11

### UPDATED: 
- **Macaw's Door** (C): Fixed the whispering_door's missing item texture - [#1115](https://github.com/MehVahdJukaar/WoodGood/issues/1115)
