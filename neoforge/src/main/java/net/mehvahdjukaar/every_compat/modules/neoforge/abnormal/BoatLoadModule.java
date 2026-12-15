package net.mehvahdjukaar.every_compat.modules.neoforge.abnormal;

import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.every_compat.api.ItemOnlyEntrySet;
import net.mehvahdjukaar.every_compat.misc.UtilityTexture;
import net.mehvahdjukaar.every_compat.modules.EveryCompatModule;
import net.mehvahdjukaar.moonlight.api.misc.Registrator;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.mehvahdjukaar.moonlight.api.resources.BlockTypeResTransformer;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.DispenserHelper;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

//SUPPORT: v6.0.1+
public class BoatLoadModule extends EveryCompatModule {
    public final ItemOnlyEntrySet<WoodType, Item> largeBoats;
    public final ItemOnlyEntrySet<WoodType, Item> furnaceBoats;
    public EntityType<WoodLargeBoat> largeBoatEntity;
    public EntityType<WoodFurnaceBoat> furnaceBoatEntity;
    private final Map<String, ResourceLocation> entityTextures = new ConcurrentHashMap<>();

    public static BoatLoadModule INSTANCE;

    public BoatLoadModule(String modId) {
        super(modId, "abnbl");
        INSTANCE = this;
        ResourceKey<CreativeModeTab> tab = CreativeModeTabs.TOOLS_AND_UTILITIES;

        largeBoats = ItemOnlyEntrySet.builder(WoodType.class, "boat", "large",
                        getModItem("large_oak_boat"), () -> VanillaWoodTypes.OAK,
                        WoodLargeBoatItem::new
                )
                .setTab(getTab(tab))
                .requiresChildren("boat", "chest_boat") //REASON: recipes, boatload tab event
                .addTag(ItemTags.BOATS, Registries.ITEM)
                .addTag(modRes("large_boats"), Registries.ITEM)
                .addRecipe(modRes("large_oak_boat"))
                .build();
        this.addEntry(largeBoats);

        furnaceBoats = ItemOnlyEntrySet.builder(WoodType.class, "furnace_boat",
                        getModItem("oak_furnace_boat"), () -> VanillaWoodTypes.OAK,
                        WoodFurnaceBoatItem::new
                )
                .setTab(getTab(tab))
                .requiresChildren("boat", "chest_boat") //REASON: recipes, boatload tab event
                .addTag(ItemTags.BOATS, Registries.ITEM)
                .addTag(modRes("furnace_boats"), Registries.ITEM)
                .addRecipe(modRes("oak_furnace_boat"))
                .build();
        this.addEntry(furnaceBoats);

        if (PlatHelper.getPhysicalSide().isClient()) {
            BoatLoadClient.init(this);
        }
    }

    @Override
    public void onModSetup() {
        super.onModSetup();
        largeBoats.items.forEach((w, i) -> DispenserHelper.registerCustomBehavior(
                new WoodBoatDispenseBehavior(i, (l, x, y, z) -> new WoodLargeBoat(l, x, y, z, w))));
        furnaceBoats.items.forEach((w, i) -> DispenserHelper.registerCustomBehavior(
                new WoodBoatDispenseBehavior(i, (l, x, y, z) -> new WoodFurnaceBoat(l, x, y, z, w))));
    }

    @Override
    public void registerEntities(Registrator<EntityType<?>> registry) {
        ResourceLocation largeId = EveryCompat.res(shortenedId() + "/large_boat");
        largeBoatEntity = EntityType.Builder.<WoodLargeBoat>of(WoodLargeBoat::new, MobCategory.MISC)
                .sized(2.5f, 0.5625f).eyeHeight(0.5625f).clientTrackingRange(10).build(largeId.toString());
        registry.register(largeId, largeBoatEntity);

        ResourceLocation furnaceId = EveryCompat.res(shortenedId() + "/furnace_boat");
        furnaceBoatEntity = EntityType.Builder.<WoodFurnaceBoat>of(WoodFurnaceBoat::new, MobCategory.MISC)
                .sized(1.375f, 0.5625f).eyeHeight(0.5625f).clientTrackingRange(10).build(furnaceId.toString());
        registry.register(furnaceId, furnaceBoatEntity);
    }

    public ResourceLocation getEntityTexture(WoodType wood, boolean furnace, boolean lit) {
        return entityTextures.computeIfAbsent(wood.getId() + "/" + furnace + "/" + lit, k -> {
            Item boat = (furnace ? furnaceBoats : largeBoats).items.get(wood);
            String base = furnace ? (lit ? "entity/furnace_boat/oak_on" : "entity/furnace_boat/oak") : "entity/large_boat/oak";
            String path = BlockTypeResTransformer.replaceFullGenericType(base, wood, Utils.getID(boat), "oak", null, 2);
            return EveryCompat.res(path).withPrefix("textures/").withSuffix(".png");
        });
    }

    @Override
    public void addDynamicClientResources(Consumer<ResourceGenTask> executor) {
        super.addDynamicClientResources(executor);

        executor.accept((manager, sink) -> {
            UtilityTexture.addBoatTextureEntity(furnaceBoats,
                    modRes("entity/furnace_boat/oak_on"), EveryCompat.res("entity/furnace_boat_mask"),
                    manager, sink);

            UtilityTexture.addBoatTextureEntity(furnaceBoats,
                    modRes("entity/furnace_boat/oak"), EveryCompat.res("entity/furnace_boat_mask"),
                    manager, sink);

            UtilityTexture.addBoatTextureItem(furnaceBoats,
                    modRes("item/oak_furnace_boat"), EveryCompat.res("item/furnace_boat_mask"),
                    manager, sink);

            UtilityTexture.addBoatTextureEntity(largeBoats,
                    modRes("entity/large_boat/oak"), null, manager, sink);

            UtilityTexture.addBoatTextureItem(largeBoats,
                    modRes("item/large_oak_boat"), null, manager, sink);
        });
    }

    @Override
    public List<String> getAlreadySupportedMods() {
        return List.of(
                "abundant_atmosphere"
        );
    }
}
