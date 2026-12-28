package net.mehvahdjukaar.every_compat.modules.macaw;

import net.mehvahdjukaar.every_compat.api.RenderLayer;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.every_compat.misc.CompatSpritesHelper;
import net.mehvahdjukaar.every_compat.modules.EveryCompatModule;
import net.mehvahdjukaar.moonlight.api.set.leaves.LeavesType;
import net.mehvahdjukaar.moonlight.api.set.leaves.VanillaLeavesTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;

import static net.mehvahdjukaar.every_compat.misc.UtilityTag.commonTag;

///SUPPORT v1.2.1+
public abstract class MacawFencesModuleAbstract extends EveryCompatModule {

    public final SimpleEntrySet<WoodType, Block> picketFences,
            stockadeFences,
            horseFences,
            wiredFences,
            pyramidGates,
            highleyGates,
            curvedGate;
    public final SimpleEntrySet<LeavesType, Block> hedges;

    public MacawFencesModuleAbstract(String modId) {
        super(modId, "mcf");
        Identifier tab = getTabKey();

        picketFences = SimpleEntrySet.builder(WoodType.class, "picket_fence",
                        getModBlock("oak_picket_fence"), () -> VanillaWoodTypes.OAK,
                        this::newFenceBlock
                )
                //TEXTURES: log, planks
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.FENCES, Registries.BLOCK, Registries.ITEM)
                .addTag(commonTag("fences/wooden"), Registries.BLOCK, Registries.ITEM)
                .addTag(commonTag("fences"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(picketFences);

        stockadeFences = SimpleEntrySet.builder(WoodType.class, "stockade_fence",
                        getModBlock("oak_stockade_fence"), () -> VanillaWoodTypes.OAK,
                        this::newFenceBlock
                )
                //TEXTURES: log, planks
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.FENCES, Registries.BLOCK, Registries.ITEM)
                .addTag(BlockTags.WOODEN_FENCES, Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("stockade_fences"), Registries.BLOCK)
                .addTag(commonTag("fences/wooden"), Registries.BLOCK, Registries.ITEM)
                .addTag(commonTag("fences"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(stockadeFences);

        horseFences = SimpleEntrySet.builder(WoodType.class, "horse_fence",
                        getModBlock("oak_horse_fence"), () -> VanillaWoodTypes.OAK,
                        this::newFenceBlock
                )
                .requiresChildren("stripped_log") //REASON: textures
                //TEXTURES: log, stripped_log (inventory), planks (inventory)
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.FENCES, Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("horse_fences"), Registries.BLOCK)
                .addTag(commonTag("fences/wooden"), Registries.BLOCK, Registries.ITEM)
                .addTag(commonTag("fences"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(horseFences);

        wiredFences = SimpleEntrySet.builder(WoodType.class, "wired_fence",
                        getModBlock("oak_wired_fence"), () -> VanillaWoodTypes.OAK,
                        this::newWiredFence
                )
                //TEXTURES: log
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.FENCES, Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("wired_fences"), Registries.BLOCK)
                .addTag(commonTag("fences/wooden"), Registries.BLOCK, Registries.ITEM)
                .addTag(commonTag("fences"), Registries.BLOCK, Registries.ITEM)
                .setTab(getTab(tab))
                .defaultRecipe()
                .setRenderType(RenderLayer.CUTOUT)
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(wiredFences);

        pyramidGates = SimpleEntrySet.builder(WoodType.class, "pyramid_gate",
                        getModBlock("oak_pyramid_gate"), () -> VanillaWoodTypes.OAK,
                        this::newFenceGateBlock
                )
                //TEXTURES: log, planks
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.UNSTABLE_BOTTOM_CENTER, Registries.BLOCK)
                .addTag(BlockTags.FENCE_GATES, Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("pyramid_gates"), Registries.BLOCK)
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(pyramidGates);

        highleyGates = SimpleEntrySet.builder(WoodType.class, "highley_gate",
                        getModBlock("oak_highley_gate"), () -> VanillaWoodTypes.OAK,
                        this::newFenceGateBlock
                )
                //TEXTURES: log
                .addTag(BlockTags.UNSTABLE_BOTTOM_CENTER, Registries.BLOCK)
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.FENCE_GATES, Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("highley_gates"), Registries.BLOCK)
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(highleyGates);

        curvedGate = SimpleEntrySet.builder(WoodType.class, "curved_gate",
                        getModBlock("oak_curved_gate"), () -> VanillaWoodTypes.OAK,
                        this::newDoubleGate
                )
                .setProperties(w -> Utils.copyPropertySafe(getModBlock("oak_curved_gate").get()).sound(w.getSound()))
                //TEXTURES: log, planks
                .addTag(BlockTags.MINEABLE_WITH_AXE, Registries.BLOCK)
                .addTag(BlockTags.UNSTABLE_BOTTOM_CENTER, Registries.BLOCK)
                .addTag(BlockTags.FENCE_GATES, Registries.BLOCK, Registries.ITEM)
                .addTag(modRes("curved_double_gates"), Registries.BLOCK)
//                .addTag(BlockTags.FENCES, Registries.BLOCK)
//                .addTag(BlockTags.WOODEN_FENCES, Registries.BLOCK)
//                .addTag(BlockTags.WALLS, Registries.BLOCK)
//                .addTag(commonTag("fences/wooden"))
//                .addTag(commonTag("fences"))
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludedWoodTypes() //REASON: look at its Javadoc for the reason
                .build();
        this.addEntry(curvedGate);

        hedges = SimpleEntrySet.builder(LeavesType.class, "hedge",
                        getModBlock("oak_hedge"), () -> VanillaLeavesTypes.OAK,
                        this::newFenceHitbox
                )
                //TEXTURES: leaves
//                .addCondition(l -> !l.getId().toString().equals("regions_unexplored:apple_oak")) // there should be a way to fix the color of the leave being grey
                .addTag(BlockTags.MINEABLE_WITH_HOE, Registries.BLOCK)
                .addTag(BlockTags.FENCES, Registries.BLOCK)
                .addTag(BlockTags.WALLS, Registries.BLOCK)
                .addTag(ItemTags.WALLS, Registries.ITEM)
                .addTag(modRes("hedges"), Registries.BLOCK)
                .setTab(getTab(tab))
                .defaultRecipe()
                .copyParentTint()
                .addModelTransform(m -> m.replaceWithTextureFromChild("mcwfences:block/oak_leaves",
                        "leaves", CompatSpritesHelper.LOOKS_LIKE_LEAF_TEXTURE))
                .setRenderType(RenderLayer.CUTOUT_MIPPED)
                .copyParentDrop() //REASON: ensure block's dropping when Diagonal Fences is installed
                .excludeBlockTypes("regions_unexplored:flowering") //REASON: Below have no leave texture
                .build();
        this.addEntry(hedges);
    }

    public abstract Identifier getTabKey();

    public abstract Block newFenceBlock(WoodType woodType, BlockBehaviour.Properties p);
    public abstract Block newFenceGateBlock(WoodType woodType, BlockBehaviour.Properties p);
    public abstract Block newWiredFence(WoodType woodType, BlockBehaviour.Properties p);
    public abstract Block newDoubleGate(WoodType woodType, BlockBehaviour.Properties p);
    public abstract Block newFenceHitbox(LeavesType leavesType, BlockBehaviour.Properties p);

}
