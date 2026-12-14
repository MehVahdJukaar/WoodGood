package net.mehvahdjukaar.every_compat;

import net.mehvahdjukaar.every_compat.api.CompatModule;
import net.mehvahdjukaar.every_compat.modules.another_furniture.AnotherFurnitureModule;
import net.mehvahdjukaar.every_compat.modules.beautiful_campfires.BeautifulCampfiresModule;
import net.mehvahdjukaar.every_compat.modules.blockus.BlockusModule;
import net.mehvahdjukaar.every_compat.modules.building_but_better.BuildingButBetterModule;
import net.mehvahdjukaar.every_compat.modules.camp_chair.CampChairModule;
import net.mehvahdjukaar.every_compat.modules.chipped.*;
import net.mehvahdjukaar.every_compat.modules.copper_age_backport.CopperAgeBackportModule;
import net.mehvahdjukaar.every_compat.modules.dawn_of_time.DawnOfTimeModule;
import net.mehvahdjukaar.every_compat.modules.decorative_blocks.DecorativeBlocksModule;
import net.mehvahdjukaar.every_compat.modules.exlines.BarkCarpetsModule;
import net.mehvahdjukaar.every_compat.modules.farmersdelight.FarmersDelightModule;
import net.mehvahdjukaar.every_compat.modules.friendsandfoes.FriendsAndFoesModule;
import net.mehvahdjukaar.every_compat.modules.furnish.FurnishModule;
import net.mehvahdjukaar.every_compat.modules.handcrafted.HandcraftedModule;
import net.mehvahdjukaar.every_compat.modules.hearth_and_home.HearthAndHomeModule;
import net.mehvahdjukaar.every_compat.modules.lieonlion.MoreChestVariantsModule;
import net.mehvahdjukaar.every_compat.modules.lieonlion.MoreCraftingTablesModule;
import net.mehvahdjukaar.every_compat.modules.missing_wilds.MissingWildModule;
import net.mehvahdjukaar.every_compat.modules.more_beautiful_torches.MoreBeautifulTorches;
import net.mehvahdjukaar.every_compat.modules.mrcrayfish.BackpackedModule;
import net.mehvahdjukaar.every_compat.modules.mrcrayfish.RefurbishedFurnitureModule;
import net.mehvahdjukaar.every_compat.modules.quark.QuarkModule;
import net.mehvahdjukaar.every_compat.modules.rechiseled.RechiseledModuleBlock;
import net.mehvahdjukaar.every_compat.modules.rechiseled.RechiseledModuleSlab;
import net.mehvahdjukaar.every_compat.modules.rechiseled.RechiseledModuleStairs;
import net.mehvahdjukaar.every_compat.modules.storage_drawers.StorageDrawersModule;
import net.mehvahdjukaar.every_compat.modules.stylish_stiles.StylishStilesModule;
import net.mehvahdjukaar.every_compat.modules.table_top_craft.TableTopCraftModule;
import net.mehvahdjukaar.every_compat.modules.twigs.TwigsModule;
import net.mehvahdjukaar.every_compat.modules.valhelsia_furniture.ValhelsiaFurnitureModule;
import net.mehvahdjukaar.every_compat.modules.variants.VariantVanillaBlocksModule;
import net.mehvahdjukaar.every_compat.modules.villagers_plus.VillagersPlusModule;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;

import java.util.List;

import static net.mehvahdjukaar.every_compat.EveryCompat.*;
import static net.mehvahdjukaar.every_compat.configs.UnsafeDisablerConfigs.INCLUDE_ALL_WOOD_MODULES;

public class EveryCompatCommon {

    protected void initialize() {
        EveryCompat.init();

        this.addModules();

        EveryCompat.forAllModules(CompatModule::onModInit);

        if (PlatHelper.getPhysicalSide().isClient()) {
            EveryCompatClient.init();
        }
    }

    protected void addModules() {

        if (INCLUDE_ALL_WOOD_MODULES.get()) {

//!! =============================================== Add Other Compat Mods ========================================== \\
            addOtherCompatMod("compatoplenty", "biomesoplenty",
                    "twigs", "farmersdelight", "quark", "woodworks", "boatload");
            addOtherCompatMod("compat_makeover", "biomemakeover",
                    "habitat", "farmersdelight", "quark", "decorative_blocks");
            addOtherCompatMod("decorative_compat", "biomesoplenty", "decorative_blocks");
            addOtherCompatMod("storagedrawersunlimited", "biomesoplenty", "storagedrawers");
            addOtherCompatMod("lolmcvbop", "biomesoplenty", "lolmcv");
            addOtherCompatMod("lolmcvbmo", "biomemakeover", "lolmcv");
            addOtherCompatMod("arts_and_crafts_compat", "arts_and_crafts",
                    "twigs", "decorative_blocks", "farmersdelight", "dramaticdoors");

            addOtherCompatMod("ascended_quark", List.of("aether", "deep_aether"), "quark");

            // Farmer's Delight
            addOtherCompatMod("natures_delight", "natures_spirit", "farmersdelight");
            addOtherCompatMod("undergardendelight", "undergarden", "farmersdelight");
            addOtherCompatMod("windswept_delights", "windswept", "farmersdelight");

            // Macaw's Addon
            addOtherCompatMod("macawsbridgesbop", "biomesoplenty", "mcwbridges");
            addOtherCompatMod("macawbridgesbyg", "biomeswevegone", "mcwbridges");
            addOtherCompatMod("mcwfencesbop", "biomesoplenty", "mcwfences");
            addOtherCompatMod("mcwfencesbyg", "biomeswevegone", "mcwfences");
            addOtherCompatMod("macawsroofsbop", "biomesoplenty", "mcwroofs");
            addOtherCompatMod("macawsroofsbyg", "biomeswevegone", "mcwroofs");
            addOtherCompatMod("mcwbyg", List.of("biomeswevegone", "byg"),
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");
            addOtherCompatMod("mcwbiomesoplenty", "biomesoplenty",
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");
            addOtherCompatMod("mcwmoddinglegacy", List.of("blue_skies", "premium_wood"),
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");
            addOtherCompatMod("mcwabnormals", List.of("buzzier_bees", "environmental", "upgrade_aquatic", "autumnity", "endergetic", "atmospheric", "caverns_and_chasms"),
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");
            addOtherCompatMod("mcwterraformersmc", List.of("terrestria", "traverse", "cinderscape"),
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");
            addOtherCompatMod("mcwaurora", "enhanced_mushrooms",
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");
            addOtherCompatMod("mcwquark", "quark",
                    "mcwbridges", "mcwroofs", "mcwfences", "mcwfurnitures", "mcwstairs", "mcwdoors", "mcwtrpdoors", "mcwpaths", "mcwwindows");

            // Abnormals Delight
            addOtherCompatMod("abnormals_delight",
                    List.of("autumnity", "upgrade_aquatic", "environmental", "atmospheric", "endergetic", "caverns_and_chasms"),
                    "farmersdelight");

            // More Beautiful Torches
            addOtherCompatMod("more_beautiful_torches_bop", "biomesoplenty", "more_beautiful_torches");

            //!! =========================================== Add Modules ==================================================== \\
            addIfLoaded("another_furniture", () -> AnotherFurnitureModule::new);
            addIfLoaded("backpacked", () -> BackpackedModule::new);
            addIfLoaded("barkcarpets", () -> BarkCarpetsModule::new); // Exline's
            if (PlatHelper.isModLoaded("bbb")) {
                //noinspection DataFlowIssue
                if (PlatHelper.getModVersion("bbb").matches("2.0pre\\d+"))
                    addIfLoaded("bbb", () -> BuildingButBetterModule::new);
            }
            addIfLoaded("beautifulcampfires", () -> BeautifulCampfiresModule::new);
            addIfLoaded("blockus", () -> BlockusModule::new);
            addIfLoaded("campchair", () -> CampChairModule::new);
            addMultipleIfLoaded("chipped", () -> ChippedMainModule::new, () -> ChippedLogModule::new, () -> ChippedDoorModule::new, () -> ChippedGlassModule::new, () -> ChippedLeavesModule::new);
            addIfLoaded("copperagebackport", () -> CopperAgeBackportModule::new);
            addIfLoaded("dawnoftimebuilder", () -> DawnOfTimeModule::new);
            addIfLoaded("decorative_blocks", () -> DecorativeBlocksModule::new);
            addIfLoaded("farmersdelight", () -> FarmersDelightModule::new);
            addIfLoaded("friendsandfoes", () -> FriendsAndFoesModule::new);
            addIfLoaded("furnish", () -> FurnishModule::new);
            addIfLoaded("handcrafted", () -> HandcraftedModule::new);
            addIfLoaded("hearth_and_home", () -> HearthAndHomeModule::new);
            addIfLoaded("lolmct", () -> MoreCraftingTablesModule::new);
            addIfLoaded("lolmcv", () -> MoreChestVariantsModule::new);
            addIfLoaded("missingwilds", () -> MissingWildModule::new);
            addIfLoaded("more_beautiful_torches", () -> MoreBeautifulTorches::new);
            addIfLoaded("quark", () -> QuarkModule::new);
            addMultipleIfLoaded("rechiseled", () -> RechiseledModuleBlock::new, () -> RechiseledModuleSlab::new, () -> RechiseledModuleStairs::new);
            addIfLoaded("refurbished_furniture", () -> RefurbishedFurnitureModule::new);
            addIfLoaded("storagedrawers", () -> StorageDrawersModule::new);
            addIfLoaded("stylishstiles", () -> StylishStilesModule::new);
            addIfLoaded("table_top_craft", () -> TableTopCraftModule::new);
            addIfLoaded("twigs", () -> TwigsModule::new);
            addIfLoaded("valhelsia_furniture", () -> ValhelsiaFurnitureModule::new);
            addIfLoaded("variantvanillablocks", () -> VariantVanillaBlocksModule::new);
            addIfLoaded("villagersplus", () -> VillagersPlusModule::new);

        }
    }
}
