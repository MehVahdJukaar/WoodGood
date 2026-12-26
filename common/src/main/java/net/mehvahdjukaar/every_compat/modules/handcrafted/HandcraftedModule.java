package net.mehvahdjukaar.every_compat.modules.handcrafted;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import earth.terrarium.handcrafted.common.blocks.*;
import earth.terrarium.handcrafted.common.blocks.trims.CornerTrimBlock;
import earth.terrarium.handcrafted.common.blocks.trims.PillarTrimBlock;
import earth.terrarium.handcrafted.common.tags.ModBlockTags;
import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.every_compat.api.RenderLayer;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.every_compat.modules.EveryCompatModule;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.mehvahdjukaar.moonlight.api.resources.RPUtils;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.function.Consumer;

import static net.mehvahdjukaar.every_compat.misc.TaskRunnerWithFailureCollection.forEachSafely;

//SUPPORT: v4.0.2+
public class HandcraftedModule extends EveryCompatModule {

    public final SimpleEntrySet<WoodType, Block> chair;
    public final SimpleEntrySet<WoodType, Block> table;
    public final SimpleEntrySet<WoodType, Block> bench;
    public final SimpleEntrySet<WoodType, Block> couch;
    public final SimpleEntrySet<WoodType, Block> fancy_bed;
    public final SimpleEntrySet<WoodType, Block> dining_bench;
    public final SimpleEntrySet<WoodType, Block> nightstand;
    public final SimpleEntrySet<WoodType, Block> desk;
    public final SimpleEntrySet<WoodType, Block> side_table;
    public final SimpleEntrySet<WoodType, Block> counter;
    public final SimpleEntrySet<WoodType, Block> cupboard;
    public final SimpleEntrySet<WoodType, Block> drawer;
    public final SimpleEntrySet<WoodType, Block> shelf;
    public final SimpleEntrySet<WoodType, Block> pillarTrim;
    public final SimpleEntrySet<WoodType, Block> cornerTrim;

    public static final ArrayList<Block> EC_FANCY_BEDS = (PlatHelper.isModLoaded("sleep_tight")) ? new ArrayList<>() : null;

    public HandcraftedModule(String modId) {
        super(modId, "hc");
        ResourceLocation tab = modRes("main");

        chair = SimpleEntrySet.builder(WoodType.class, "chair",
                        getModBlock("oak_chair"), () -> VanillaWoodTypes.OAK,
                        w -> new ChairBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/chair/oak_chair"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("chairs"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(chair);

        table = SimpleEntrySet.builder(WoodType.class, "table",
                        getModBlock("oak_table"), () -> VanillaWoodTypes.OAK,
                        w -> new TableBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/table/table/oak_table"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(ModBlockTags.TABLE_CONNECTABLE, Registries.BLOCK)
                .addTag(modRes("tables"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(table);

        bench = SimpleEntrySet.builder(WoodType.class, "bench",
                        getModBlock("oak_bench"), () -> VanillaWoodTypes.OAK,
                        w -> new BenchBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/bench/oak_bench"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("wooden_benches"), Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("benches"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(bench);

        couch = SimpleEntrySet.builder(WoodType.class, "couch",
                        getModBlock("oak_couch"), () -> VanillaWoodTypes.OAK,
                        w -> new CouchBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/couch/oak_couch"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("couches"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(couch);

        var fancyBedBuilder = SimpleEntrySet.builder(WoodType.class, "fancy_bed",
                        getModBlock("oak_fancy_bed"), () -> VanillaWoodTypes.OAK,
                        w -> new FancyBedBlock(Utils.copyPropertySafe(Blocks.WHITE_BED))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/fancy_bed/single/oak_fancy_bed"))
                .addTexture(modRes("block/fancy_bed/double/oak_fancy_bed"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("fancy_beds"), Registries.BLOCK, Registries.ITEM)
                .addTag(BlockTags.BEDS, Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .copyParentDrop();
        if (PlatHelper.isModLoaded("sleep_tight")) fancyBedBuilder.addTile(getModTile("sleep_tight:compat_bed"));
        fancy_bed = fancyBedBuilder.build();
        this.addEntry(fancy_bed);

        dining_bench = SimpleEntrySet.builder(WoodType.class, "dining_bench",
                        getModBlock("oak_dining_bench"), () -> VanillaWoodTypes.OAK,
                        w -> new DiningBenchBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/dining_bench/oak_dining_bench"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("dining_benches"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(dining_bench);

        nightstand = SimpleEntrySet.builder(WoodType.class, "nightstand",
                        getModBlock("oak_nightstand"), () -> VanillaWoodTypes.OAK,
                        w -> new NightstandBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .addTile(getModTile("container"))
                .setRenderType(RenderLayer.CUTOUT)
                .addTextureM(modRes("block/table/nightstand/oak_nightstand"), EveryCompat.res("block/hc/table/oak_nightstand_m"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(ModBlockTags.TABLE_CONNECTABLE, Registries.BLOCK)
                .addTag(modRes("nightstands"), Registries.BLOCK,  Registries.ITEM)
                .setTab(getTab(tab))
                .defaultRecipe()
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .build();
        this.addEntry(nightstand);

        desk = SimpleEntrySet.builder(WoodType.class, "desk",
                        getModBlock("oak_desk"), () -> VanillaWoodTypes.OAK,
                        w -> new DeskBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .addTile(getModTile("container"))
                .setRenderType(RenderLayer.CUTOUT_MIPPED)
                .addTextureM(modRes("block/table/desk/oak_desk"), EveryCompat.res("block/hc/table/oak_desk_m"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(ModBlockTags.TABLE_CONNECTABLE, Registries.BLOCK)
                .addTag(modRes("desks"), Registries.BLOCK,  Registries.ITEM)
                .setTab(getTab(tab))
                .defaultRecipe()
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .build();
        this.addEntry(desk);

        side_table = SimpleEntrySet.builder(WoodType.class, "side_table",
                        getModBlock("oak_side_table"), () -> VanillaWoodTypes.OAK,
                        w -> new SideTableBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .addTile(getModTile("container"))
                .setRenderType(RenderLayer.CUTOUT)
                .addTextureM(modRes("block/table/side_table/oak_side_table"), EveryCompat.res("block/hc/table/oak_side_table_m"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("side_tables"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(side_table);

        counter = SimpleEntrySet.builder(WoodType.class, "counter",
                        getModBlock("acacia_counter"), () -> VanillaWoodTypes.ACACIA,
                        w -> new CounterBlock(Utils.copyPropertySafe(w.planks))
                )
                .addTile(getModTile("container"))
                .addTextureM(modRes("block/counter/acacia_counter_1"), EveryCompat.res("block/hc/counter/oak_counter_1_m"))
                .addTextureM(modRes("block/counter/acacia_counter_2"), EveryCompat.res("block/hc/counter/oak_counter_2_m"))
                .addTextureM(modRes("block/counter/acacia_counter_3"), EveryCompat.res("block/hc/counter/oak_counter_3_m"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("counters"), Registries.BLOCK,  Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                //NOTE: the models/block files are modified below to correct the texture for "top"
                .build();
        this.addEntry(counter);

        cupboard = SimpleEntrySet.builder(WoodType.class, "cupboard",
                        getModBlock("oak_cupboard"), () -> VanillaWoodTypes.OAK,
                        w -> new CupboardBlock(Utils.copyPropertySafe(w.planks))
                )
                .addTile(getModTile("container"))
                .addTextureM(modRes("block/cupboard/oak/cupboard_1"), EveryCompat.res("block/hc/cupboard/cupboard_1_m"))
                .addTextureM(modRes("block/cupboard/oak/cupboard_2"), EveryCompat.res("block/hc/cupboard/cupboard_2_m"))
                .addTexture(modRes("block/cupboard/oak/cupboard_back"))
                .addTexture(modRes("block/cupboard/oak/cupboard_side"))
                .addTexture(modRes("block/cupboard/oak/cupboard_top"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("cupboards"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(cupboard);

        drawer = SimpleEntrySet.builder(WoodType.class, "drawer",
                        getModBlock("oak_drawer"), () -> VanillaWoodTypes.OAK,
                        w -> new DrawerBlock(Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .addTile(getModTile("container"))
                .addTextureM(modRes("block/drawer/oak/front_1/drawer_left"), EveryCompat.res("block/hc/drawer/front_1/drawer_left_m"))
                .addTextureM(modRes("block/drawer/oak/front_1/drawer_middle"), EveryCompat.res("block/hc/drawer/front_1/drawer_middle_m"))
                .addTextureM(modRes("block/drawer/oak/front_1/drawer_right"), EveryCompat.res("block/hc/drawer/front_1/drawer_right_m"))
                .addTextureM(modRes("block/drawer/oak/front_1/drawer_single"), EveryCompat.res("block/hc/drawer/front_1/drawer_single_m"))
                .addTextureM(modRes("block/drawer/oak/front_2/drawer_left"), EveryCompat.res("block/hc/drawer/front_2/drawer_left_m"))
                .addTextureM(modRes("block/drawer/oak/front_2/drawer_middle"), EveryCompat.res("block/hc/drawer/front_2/drawer_middle_m"))
                .addTextureM(modRes("block/drawer/oak/front_2/drawer_right"), EveryCompat.res("block/hc/drawer/front_2/drawer_right_m"))
                .addTextureM(modRes("block/drawer/oak/front_2/drawer_single"), EveryCompat.res("block/hc/drawer/front_2/drawer_single_m"))
                .addTextureM(modRes("block/drawer/oak/front_3/drawer_left"), EveryCompat.res("block/hc/drawer/front_3/drawer_left_m"))
                .addTextureM(modRes("block/drawer/oak/front_3/drawer_middle"), EveryCompat.res("block/hc/drawer/front_3/drawer_middle_m"))
                .addTextureM(modRes("block/drawer/oak/front_3/drawer_right"), EveryCompat.res("block/hc/drawer/front_3/drawer_right_m"))
                .addTextureM(modRes("block/drawer/oak/front_3/drawer_single"), EveryCompat.res("block/hc/drawer/front_3/drawer_single_m"))
                .addTextureM(modRes("block/drawer/oak/front_4/drawer"), EveryCompat.res("block/hc/drawer/front_4/drawer_m"))
                .addTexture(modRes("block/drawer/oak/drawer_back"))
                .addTexture(modRes("block/drawer/oak/drawer_bottom"))
                .addTexture(modRes("block/drawer/oak/drawer_side_left"))
                .addTexture(modRes("block/drawer/oak/drawer_side_right"))
                .addTexture(modRes("block/drawer/oak/drawer_top"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("drawers"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(drawer);

        shelf = SimpleEntrySet.builder(WoodType.class, "shelf",
                        getModBlock("oak_shelf"), () -> VanillaWoodTypes.OAK,
                        w -> new ShelfBlock(Utils.copyPropertySafe(w.planks))
                )
                .addTile(getModTile("container"))
                .addTexture(modRes("block/shelf/oak/shelf_back"))
                .addTexture(modRes("block/shelf/oak/shelf_left"))
                .addTexture(modRes("block/shelf/oak/shelf_middle"))
                .addTexture(modRes("block/shelf/oak/shelf_right"))
                .addTexture(modRes("block/shelf/oak/shelf_side_left"))
                .addTexture(modRes("block/shelf/oak/shelf_side_right"))
                .addTexture(modRes("block/shelf/oak/shelf_single"))
                .addTexture(modRes("block/shelf/oak/shelf_top"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("shelves"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .setRenderType(RenderLayer.CUTOUT)
                .build();
        this.addEntry(shelf);

        pillarTrim = SimpleEntrySet.builder(WoodType.class, "pillar_trim",
                        getModBlock("oak_pillar_trim"), () -> VanillaWoodTypes.OAK,
                        w -> new PillarTrimBlock(true, Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT_MIPPED)
                .addTexture(modRes("block/trim/pillar/oak_pillar_trim_normal"))
                .addTexture(modRes("block/trim/pillar/oak_pillar_trim_thicc"))
                .addTexture(modRes("block/trim/pillar/oak_pillar_trim_thin"))
                .addTexture(modRes("block/trim/pillar/oak_pillar_trim_2_normal"))
                .addTexture(modRes("block/trim/pillar/oak_pillar_trim_2_thicc"))
                .addTexture(modRes("block/trim/pillar/oak_pillar_trim_2_thin"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("pillar_trims"), Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("trims"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(pillarTrim);

        cornerTrim = SimpleEntrySet.builder(WoodType.class, "corner_trim",
                        getModBlock("oak_corner_trim"), () -> VanillaWoodTypes.OAK,
                        w -> new CornerTrimBlock(true, Utils.copyPropertySafe(w.planks).noOcclusion())
                )
                .setRenderType(RenderLayer.CUTOUT_MIPPED)
                .addTexture(modRes("block/trim/corner/oak_corner_trim_normal"))
                .addTexture(modRes("block/trim/corner/oak_corner_trim_thicc"))
                .addTexture(modRes("block/trim/corner/oak_corner_trim_thin"))
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(modRes("corner_trims"), Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("trims"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .addCustomItem((w, b, p) -> new BlockItem(b, p))
                .defaultRecipe()
                .build();
        this.addEntry(cornerTrim);

    }

    @Override
    public void onModSetup() {
        super.onModSetup();
        if (PlatHelper.isModLoaded("sleep_tight")) EC_FANCY_BEDS.addAll(fancy_bed.blocks.values());
    }

    //      ┌──────────────────────────────────────────────────────────────────────────────┐
    //      │                              Dynamic Resources                               │
    //      └──────────────────────────────────────────────────────────────────────────────┘

    @Override
    // MODELS
    public void addDynamicClientResources(Consumer<ResourceGenTask> executor) {
        super.addDynamicClientResources(executor);

        /*
         * Creating a new model file to replace the acacia_counter_acacia_planks_X because the "top" is using incorrect
         * texture. The "top" shouldn't be modified but there is no solution
        */
        String modelFile = """
            {
              "parent": "handcrafted:block/counter",
              "textures": {
                "particle": "[planks]",
                "top": "[modTexture]",
                "wood": "[blockTexture]"
              }
            }
        
        """;

        executor.accept((manager, sink) -> {

            forEachSafely("counter model", counter.blocks, (woodType, block) -> {
                for (int num = 1; num < 4; num++) {

                    //ID: everycomp:block/ shortenedId / namespace / counter/ TYPE_ counter_ num
                    String texturePath = woodType.createFullIdWith(EveryCompat.MOD_ID, "block", shortenedId(), "counter/",
                            "counter_" + num);

                    //PATH: shortenedId / namespace / TYPE _counter_acacia_planks_ num
                    String path = woodType.createPathWith(shortenedId(), "",
                            "counter_acacia_planks_" + num);

                    String planksTexture = "";

                    try {
                        planksTexture = RPUtils.findFirstBlockTextureLocation(manager, woodType.planks).toString();
                        if (planksTexture.isEmpty()) planksTexture = "particlesIsMissing";
                    } catch (FileNotFoundException ignored) {}

                    // Replace the strings
                    String modifiedModel = modelFile
                            .replace("[planks]", planksTexture)
                            .replace("[modTexture]", modId + ":block/counter/top/acacia_planks")
                            .replace("[blockTexture]", texturePath);

                    // Adding to the Resources
                    JsonElement oakJson = JsonParser.parseString(modifiedModel);
                    sink.addBlockModel(EveryCompat.res(path), oakJson);
                }

            });
        });

    }
}
