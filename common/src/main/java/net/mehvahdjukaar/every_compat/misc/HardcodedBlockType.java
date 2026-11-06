package net.mehvahdjukaar.every_compat.misc;

import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.mehvahdjukaar.moonlight.api.set.BlockType;
import net.mehvahdjukaar.moonlight.api.set.leaves.LeavesType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

import static net.mehvahdjukaar.every_compat.api.AbstractSimpleEntrySet.useDuplicationCheck;
import static net.mehvahdjukaar.every_compat.configs.UnsafeDisablerConfigs.*;

// ugly mess. Too coupled with WoodTypes|LeavesTypes and too many hardcoded exceptions
public class HardcodedBlockType {

    @Nullable
    public static Boolean isWoodBlockAlreadyRegistered(String entrySetId, String blockName, WoodType woodType, String modThatTheBlockIsFrom) {
        String woodNamespace = woodType.getNamespace();
        String woodFullId = woodType.getId().toString();

        PendingBlockInfo pendingInfo = PendingBlockInfo.of(modThatTheBlockIsFrom, woodNamespace, woodFullId, blockName);

        // create supported_modId/WoodTypeNamespace/blockName - Example: quark/biomesoplenty/redwood_ladder
        String blockId = modThatTheBlockIsFrom + "/" + woodNamespace + "/" + blockName;

        /// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ SPECIAL EXCLUSION ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

        // Exclude one WoodType from a Wood Mod
        if (WOOD_TYPES_BLACKLIST.get().stream().anyMatch(woodFullId::matches)) return true;

        // Exclude a specific WoodType Block
        if (BLOCKS_BLACKLIST.get().stream().anyMatch(blockId::matches)) return true;

        // Exclude one EntrySet from a module
        if (ENTRY_SETS_BLACKLIST.get().stream().anyMatch(entrySetId::matches)) return true;

        /// ─────────────────────────── Include Vanilla Type ────────────────────────────

        // Dawn-Of-Time's fancy-fence only has birch but no other vanilla variants
        if (pendingInfo.isForSupportedModId("dawnoftimebuilder")
                && pendingInfo.isForWoodTypeFullId("minecraft:(oak|acacia|jungle|dark_oak|spruce|mangrove|cherry)")
                && pendingInfo.isForBlockName("fancy_fence")) return false;

        // Chipped's glass & glass_panes has no Vanilla WoodTypes except OAK
        if (pendingInfo.isForSupportedModId("chipped")
                && pendingInfo.isForWoodTypeFullId("minecraft:(acacia|birch|jungle|dark_oak|spruce|mangrove|cherry|crimson|warped)")
                && pendingInfo.isForBlockName("\\w+_glass(_pane)?")) return false;

        // Vanilla-Backport's PALE_OAK_SHELF or POPLAR_SHELF caused other blocks with similar name including Another-Furniture to not be generated
        // Vanilla-Backport has built-in module and should be excluded
        if (!pendingInfo.isForSupportedModId("vanillabackport") && pendingInfo.isForWoodTypeNamespace("minecraft")
                && pendingInfo.isForBlockName("(pale_oak|poplar)_shelf")) return false;

        /// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ EXCLUDE ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

        // Exclude all of Vanilla Types that we know of. Excludes other mc namespaced added by mods
        if (isKnownVanillaWood(woodType)) return true;

        // Marvelous Menagerie Paradoxical's calamites_log is a 8x8 log and its texture won't work with supported-mod that directly use the textures
        if (pendingInfo.isForSupportedModId("mcwfences|mcwstairs") && pendingInfo.isForWoodTypeFullId("marvelous_menagerie:calamites")) return true;
        if (pendingInfo.isForSupportedModId("quark") && pendingInfo.isForWoodTypeFullId("marvelous_menagerie:calamites") && pendingInfo.isForBlockName("hollow_calamites_log")) return true;

        // The WoodType from Cobblemon's Legendary Monuments has a 32x32 texture
        if (pendingInfo.isForWoodTypeFullId("legendarymonuments:distortion")) return true;

        // Supported Mods that have supportedBlockId should be excluded due to FramedBlocks
        if (pendingInfo.isForBlockName("torch") && PlatHelper.isModLoaded("framedblocks")) return true;

        // Nature's-Spirit's joshua texture is a 8x8, it's currently excluded in Valhelaia-Structure for now - the texture generation could be improved
        if (pendingInfo.isForSupportedModId("valhelsia_structures") && pendingInfo.isForWoodTypeFullId("natures_spirit:joshua")) return true;

        // Garden-Of-The-dead's whistle, Snifferent's globar, Nethers-Exoticism's jabuticaba already has branches, Regions-Unexplored's branches is not needed
        if (pendingInfo.isForSupportedModId("regions_unexplored")
                && pendingInfo.isForWoodTypeNamespace("gardens_of_the_dead|snifferent|nethers_exoticism")
                && pendingInfo.isForBlockName("(whistlecane|globar|jabuticaba)_branch")) return true;

        // Quark's stripped_post with Ecologics must be excluded beacuse azalea_post and stripped_azalea_post's texture are identical
        if (pendingInfo.isForSupportedModId("quark") && pendingInfo.isForWoodTypeNamespace("ecologics") && pendingInfo.isForBlockName("stripped_flowering_azalea_post")) return true;


        /// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ INCLUDE ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

        // A rare case with Shutter's WISTERIA_SHUTTER that prevent Regions-Unexplored's WISTERIA from being generated
        //NOTE: Shutterhas built-in support for Environments' WISTERIA and others. It doesn't use isModLoaded() to check if Environments is installed or not, it will still register WISTERIA_SHUTTER
        if (pendingInfo.isForSupportedModId("shutter") && pendingInfo.isForWoodTypeFullId("regions_unexplored:(wisteria|willow|maple|cypress)")) return false;

        // Darker-Depths has a built-in support for Woodworks' BOARDS that caused Architects-Palette's BOARDS to be skipped
        // Windswept has BOARDS that prevent Architects-Palette's BOARDS from being registered
        if (pendingInfo.isForSupportedModId("architects_palette") && pendingInfo.isForWoodTypeNamespace("darkerdepths|windswept")) return false;

        // Valhelsia-Structures' POST, STRIPPED_POST are not generated because Quark has POST and STRIPPED_POST
        if (pendingInfo.isForSupportedModId("valhelsia_structures") && pendingInfo.isForWoodTypeNamespace("quark")) return false;

        // MURUBLIGHT_SHELF from Enderscape is preventing SHELF from Copper-Age-Backport or Another-Furniture to be generated
        if (pendingInfo.isForSupportedModId("copperagebackport|another_furniture") && pendingInfo.isForWoodTypeFullId("enderscape:murublight")) return false;

        // Curiosities' FANCIED_PLANKS is not getting generated with No-Man's-Land, PINE from Biomes-O'-Plenty & Windswept
        if (pendingInfo.isForSupportedModId("curiosities") && pendingInfo.isForWoodTypeNamespace("biomesoplenty|nomansland|windswept")) return false;

        // More-Crafting-Table-For-Forge supported Biomes-O'-Plenty's 3 WoodTypes: MAPLE, PINE, & WILLOW that prevented No-Man's-Land's 3 similar WoodTypes from generated
        if (pendingInfo.isForSupportedModId("mctb") && pendingInfo.isForWoodTypeNamespace("nomansland")) return false;

        // Minecraft's CHERRY prevent the generation of blocks with Terraqueous's CHERRY
        if (pendingInfo.isForWoodTypeFullId("terraqueous:cherry")) return false;

        // Refurbished-Furniture's oak_table wasn't generated due to Dawn-Of-Time's waxed_oak_table
        if (pendingInfo.isForSupportedModId("refurbished_furniture") && pendingInfo.isForWoodTypeFullId("dawnoftimebuilder:waxed_oak")) return false;

        // Minecraft has "mangrove" that caused the generation of blocks with The-Twilight-Forest's mangrove to be skipped.
        if (pendingInfo.isForSupportedModId("\\b(?!twilightforest).*") && pendingInfo.isForWoodTypeFullId("twilightforest:mangrove")) return false;

        // Quark's chests & ladders aren't generated with Abnormal's Wood mods | Quark's blocks with Caverns-And-Chasms' AZALEA aren't generated due to Quark's AZALEA
        if (pendingInfo.isForSupportedModId("quark") && pendingInfo.isForWoodTypeNamespace("upgrade_aquatic|autumnity|atmospheric|environmental|caverns_and_chasms")) return false;

        // Better Nether & Better End have stripped_bark as stripped_wood but bark from Bewitchment caused EC to skip
        if (pendingInfo.isForSupportedModId("bewitchment") && pendingInfo.isForWoodTypeNamespace("betternether|betterend")) return false;

        // Create's windows will be skipped blc [Let's do] Blooming Nature & Meadow already has windows
        if (pendingInfo.isForWoodTypeNamespace("bloomingnature|meadow") && pendingInfo.isForBlockName("window")) return false;

        // ArchitectPalette's boards will be skipped blc Upgrade-Aqautic already has boards but have no recipes & no item in CreativeMode
        if (pendingInfo.isForSupportedModId("architects_palette") && pendingInfo.isForWoodTypeNamespace("upgrade_aquatic") && pendingInfo.isForBlockName("driftwood_boards|river_boards")) return false;

        // Similar to above, Architect's Palette - boards will be skipped due to the existing boards in Autumnity
        if (pendingInfo.isForSupportedModId("architects_palette") && pendingInfo.isForWoodTypeNamespace("autumnity") && pendingInfo.isForBlockName("maple_boards")) return false;

        // Ensure blocks to be generated because TerraFirmaCraft has similar name of vanilla woodType (oak, acacia, so on)
        if (pendingInfo.isForWoodTypeNamespace("tfc")) return false;

        //ecologics and quark azalea. tbh not sure why needed
        if (pendingInfo.isForSupportedModId("quark") && pendingInfo.isForWoodTypeFullId("ecologics:azalea")) return false;

        // we always register everything for these (mehvahdjukaar)
        if (pendingInfo.isForSupportedModId("woodworks") && pendingInfo.isForWoodTypeNamespace("architects_palette")) return false;

        // Ensure the Architects-Palette's boards are generated with Abnormal mods (Upgrade Aquatic, Woodworks)
        if (pendingInfo.isForSupportedModId("architects_palette") && pendingInfo.isForWoodTypeNamespace("upgrade_aquatic|autumnity|atmospheric|environmental|caverns_and_chasms")) return false;

        return null;
    }

    @Nullable
    public static Boolean isLeavesBlockAlreadyRegistered(String entrySetId, String blockName, LeavesType leavesType, String modThatTheBlockIsFrom) {
        String leavesNamespace = leavesType.getNamespace();
        String leavesFullId = leavesType.getId().toString();

        String blockId = modThatTheBlockIsFrom + "/" + leavesNamespace + "/" + blockName;

        PendingBlockInfo pendingInfo = PendingBlockInfo.of(modThatTheBlockIsFrom, leavesNamespace, leavesFullId, blockName);

        /// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ SPECIAL EXCLUSION ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

        // Exclude one LeavesType from a Wood mod
        if (LEAVES_TYPES_BLACKLIST.get().stream().anyMatch(leavesFullId::matches)) return true;

        // Exclude a specific LeavesType Block
        if (BLOCKS_BLACKLIST.get().stream().anyMatch(blockId::matches)) return true;

        // Exclude one EntrySet from a module
        if (ENTRY_SETS_BLACKLIST.get().stream().anyMatch(entrySetId::matches)) return true;

        /// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ EXCLUDE ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

        // Exclude all of Vanilla Types
        if (isKnownVanillaLeaves(leavesType)) return true;

        // Productive-Trees' CHERRY_PLUM shouldn't be supported
        // REASON: Productive Trees' CHERRY_PLUM & PLUM can caused crash & it's very tricky to fix, not worth it.
        if (pendingInfo.isForSupportedModId("chipped") && pendingInfo.isForWoodTypeFullId("productivetrees:cherry_plum")) return true;

        // Chipped's LeavesType and its supported Block shouldn't be generated
        if (pendingInfo.isForSupportedModId("chipped") && pendingInfo.isForWoodTypeNamespace("chipped")) return true;

        // Traversable-Leaves' leaves is a testing item and should be excluded
        if (pendingInfo.isForWoodTypeFullId("traversable_leaves:dev_leaves")) return true;

        /// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ INCLUDE ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

        // if EntrySet has skipDuplicationCheck() then this will allow all of BlockType with Supported-Mod's block to be generated
        if (!useDuplicationCheck) return false;

        // Prevent Productive-Trees' CHERRY_PLUM_LEAVES from being added to PLUM's children
        if (pendingInfo.isForSupportedModId("chipped") && pendingInfo.isForWoodTypeFullId("productivetrees:plum") && pendingInfo.isForBlockName("cherry_plum_leaves")) return false;

        // Unrelated to Quark's ancient_leaves & Alex's Cave (ancient_leaves) should be included
        if (pendingInfo.isForSupportedModId("quark") && pendingInfo.isForWoodTypeFullId("alexscaves:ancient")) return false;

        // Macaw's Fences&Walls or MrCrayFish's Furniture - hedges will be skipped because Quark already has hedges
        if (pendingInfo.isForSupportedModId("mcwfences|cfm") && pendingInfo.isForWoodTypeNamespace("quark")) return false;

        return null;
    }

    //      ┌──────────────────────────────────────────────────────────┐
    //      │                          Record                          │
    //      └──────────────────────────────────────────────────────────┘
    protected record PendingBlockInfo(String modThatTheBlockIsFrom, String woodNamespace, String woodFullId, String blockName) {

        public static PendingBlockInfo of(String modThatTheBlockIsFrom, String woodNamespace, String woodFullId, String blockName) {
            return new PendingBlockInfo(modThatTheBlockIsFrom, woodNamespace, woodFullId, blockName);
        }

        /// Id of mod that supported-block is from
        public boolean isForSupportedModId(String modId) {
            return this.modThatTheBlockIsFrom.matches(modId);
        }

        /// The mod that new WoodType/LeavesType is from
        public boolean isForWoodTypeNamespace(String namespace) {
            return this.woodNamespace.matches(namespace);
        }

        /// Full Id of BlockType (WoodType, LeavesType)
        public boolean isForWoodTypeFullId(String fullId) {
            return this.woodFullId.matches(fullId);
        }

        /**
         * @param blockNameOrKeyword keyword or Regex or Block Name
         *                                  <br>Example (keyword): "chair"
         *                                  <br>Example (Blockname): "redwood_chair"
         *                                  <br>Example (regex): "\\w+_chair"
         */
        public boolean isForBlockName(String blockNameOrKeyword) {
            return this.blockName.matches(blockNameOrKeyword) || this.blockName.contains(blockNameOrKeyword);
        }
        
    }

    //for mods that might add in vanilla namespace
    public static boolean isKnownVanillaWood(WoodType woodType) {
        var id = woodType.getId();
        if (id.getNamespace().equals("minecraft")) {
            return VANILLA_WOODS.contains(id.getPath());
        }
        return false;
    }

    public static boolean isKnownVanillaLeaves(LeavesType leavesType) {
        var id = leavesType.getId();
        if (id.getNamespace().equals("minecraft")) {
            return VANILLA_LEAVES.contains(id.getPath());
        }
        return false;
    }

    /**
     * Like {@link BlockType#isVanilla()} but namespace-aware: a mod can register a new wood/leaves type under the
     * "minecraft" namespace, and {@link BlockType#isVanilla()} (which only checks the namespace) would wrongly treat it
     * as a vanilla type and make us skip it - leading to missing entries/textures. Use this whenever we want to exclude
     * only the *actual* vanilla types.
     */
    public static boolean isKnownVanillaType(BlockType blockType) {
        if (blockType instanceof WoodType woodType) return isKnownVanillaWood(woodType);
        if (blockType instanceof LeavesType leavesType) return isKnownVanillaLeaves(leavesType);
        // other block types (stone, ...) have no known mod-added "minecraft" variants, fall back to the namespace check
        return blockType.isVanilla();
    }

    private static final Set<String> VANILLA_WOODS = Set.of(
            "oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "mangrove", "cherry", "bamboo", "crimson", "warped", "pale_oak", "poplar"
    );

    private static final Set<String> VANILLA_LEAVES = Set.of(
            "oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "mangrove", "cherry", "bamboo", "crimson", "warped", "azalea", "flowering_azalea", "pale_oak", "poplar"
    );

    public static boolean IsBambooLike(WoodType woodType) {
        String name = Utils.getID(woodType.log).getPath();
        return name.contains("bamboo") || name.contains("_block");
    }
}
