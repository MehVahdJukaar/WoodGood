package net.mehvahdjukaar.every_compat.common_classes;

import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.every_compat.configs.ECConfigs;
import net.mehvahdjukaar.moonlight.api.resources.RPUtils;
import net.mehvahdjukaar.moonlight.api.resources.ResType;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceSink;
import net.mehvahdjukaar.moonlight.api.resources.textures.Palette;
import net.mehvahdjukaar.moonlight.api.resources.textures.Respriter;
import net.mehvahdjukaar.moonlight.api.resources.textures.TextureImage;
import net.mehvahdjukaar.moonlight.api.resources.textures.TextureOps;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.mehvahdjukaar.moonlight.core.misc.McMetaFile;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CompatChestTexture {

    // blueprint chests. mods that add wood ship them at <namespace>:textures/entity/chest/<wood>/<variant>.png
    private static final String[] MOD_CHEST_VARIANTS = {
            "normal", "normal_left", "normal_right",
            "trapped", "trapped_left", "trapped_right"
    };
    private static final String[] CHEST_TEXTURE_SUFFIXES = {
            "_chest", "_chest_left", "_chest_right",
            "_trapped_chest", "_trapped_chest_left", "_trapped_chest_right"
    };


    public static boolean copyExistingChestTextures(ResourceSink sink, ResourceManager manager,
                                                    String shortenedID, WoodType wood) {
        return copyModProvidedChestTextures(sink, manager, shortenedID, wood)
                || copyBundledChestTextures(sink, manager, shortenedID, wood);
    }

    /**
     * Copies the chest textures that the mod adding this wood already ships onto our own chest path, so hand made
     * art wins over a generated recolor. Only copies when the whole set is there, otherwise the trapped variants
     * would be missing.
     *
     * @return false if the mod has no chest textures for this wood, meaning the caller has to generate them
     */
    public static boolean copyModProvidedChestTextures(ResourceSink sink, ResourceManager manager,
                                                       String shortenedID, WoodType wood) {
        List<ResourceLocation> sources = new ArrayList<>();
        for (String variant : MOD_CHEST_VARIANTS) {
            ResourceLocation from = ResourceLocation.fromNamespaceAndPath(wood.getNamespace(),
                    "entity/chest/" + wood.getTypeName() + "/" + variant);
            ResourceLocation textureId = ResType.TEXTURES.getPath(from);

            if (manager.getResource(textureId).isEmpty()) return false;
            sources.add(textureId);
        }

        for (int idx = 0; idx < CHEST_TEXTURE_SUFFIXES.length; idx++) {
            ResourceLocation to = EveryCompat.res("entity/chest/" + shortenedID + "/" +
                    wood.getAppendableId() + CHEST_TEXTURE_SUFFIXES[idx]);

            if (sink.alreadyHasTextureAtLocation(manager, to)) continue;
            sink.copyResource(manager, sources.get(idx), ResType.TEXTURES.getPath(to), true);
        }
        return true;
    }

    private static boolean copyBundledChestTextures(ResourceSink sink, ResourceManager manager,
                                                    String shortenedID, WoodType wood) {
        for (String suffix : CHEST_TEXTURE_SUFFIXES) {
            ResourceLocation from = EveryCompat.res("entity/chest/q/" + wood.getAppendableId() + suffix);
            if (manager.getResource(ResType.TEXTURES.getPath(from)).isEmpty()) return false;
        }

        for (String suffix : CHEST_TEXTURE_SUFFIXES) {
            ResourceLocation from = EveryCompat.res("entity/chest/q/" + wood.getAppendableId() + suffix);
            ResourceLocation to = EveryCompat.res("entity/chest/" + shortenedID + "/" + wood.getAppendableId() + suffix);

            //also true for quark itself, these are already in place
            if (sink.alreadyHasTextureAtLocation(manager, to)) continue;
            sink.copyResource(manager, ResType.TEXTURES.getPath(from), ResType.TEXTURES.getPath(to), true);

            ResourceLocation m = ResType.MCMETA.getPath(from);
            if (manager.getResource(m).isPresent()) {
                sink.copyResource(manager, m, ResType.MCMETA.getPath(to), true);
            }
        }
        return true;
    }

    //      ┌──────────────────────────────────────────────────────────┐
    //      │                 Chest Texture Generation                 │
    //      └──────────────────────────────────────────────────────────┘

    public static void generateChestTexture(ResourceSink handler, ResourceManager manager,
                                            String shortenedID, WoodType wood,
                                            ResourceLocation baseLoc, ResourceLocation baseMaskLoc, ResourceLocation baseOverlayLoc,
                                            ResourceLocation trappedOverlayLoc,
                                            int darkControl
    ) {
        generateChestTexture(handler, manager, shortenedID, wood, baseLoc, baseMaskLoc, baseOverlayLoc, trappedOverlayLoc,
                darkControl, 0);
    }

    public static void generateChestTexture(ResourceSink sink, ResourceManager manager,
                                            String shortenedID, WoodType wood,
                                            ResourceLocation baseLoc, ResourceLocation baseMaskLoc, ResourceLocation baseOverlayLoc,
                                            ResourceLocation trappedOverlayLoc
    ) {
        generateChestTexture(sink, manager, shortenedID, wood, baseLoc, baseMaskLoc, baseOverlayLoc, trappedOverlayLoc,
                0, 0);
    }

    /**
     * Generate a texture for chest and trapped_chest
     *
     * @param darkControl
     * <Ol>
     *     <li>1: Darkening 2nd darkest and 3rd darkest by 10% - OPTIONAL: darkestOffset can offset</li>
     *     <li>2: Modifying Planks' texture to have Average Contrast</li>
     * </ol>
     */
    public static void generateChestTexture(ResourceSink sink, ResourceManager manager, String shortenedID, WoodType wood,
                                            ResourceLocation baseLoc, ResourceLocation baseMaskLoc, ResourceLocation baseOverlayLoc,
                                            ResourceLocation trappedOverlayLoc, int darkControl, int darkestOffset) {
        generateChestTexture(sink, manager, shortenedID, wood, baseLoc, baseMaskLoc, baseOverlayLoc, trappedOverlayLoc,
                darkControl, darkestOffset, "_chest", "_trapped_chest");
    }

    public static void generateChestTexture(ResourceSink sink, ResourceManager manager, String shortenedID, WoodType wood,
                                            ResourceLocation baseLoc, ResourceLocation baseMaskLoc, ResourceLocation baseOverlayLoc,
                                            ResourceLocation trappedOverlayLoc, int darkControl, int darkestOffset,
                                            String normalSuffix, String trappedSuffix) {

        try (TextureImage texture = TextureImage.open(manager, baseLoc);
             @Nullable TextureImage mask = (baseMaskLoc == null) ? null : TextureImage.open(manager, baseMaskLoc);
             TextureImage baseOverlay = TextureImage.open(manager, baseOverlayLoc);
             @Nullable TextureImage trappedOverlay = (trappedOverlayLoc == null) ? null : TextureImage.open(manager, trappedOverlayLoc);
        ) {

            // ────────────────────────────── Resourcelocation Setup ───────────────────────────────
            String path = "entity/chest/" + shortenedID + "/" + wood.getAppendableId() + normalSuffix;
            String trapped_path = "entity/chest/" + shortenedID + "/" + wood.getAppendableId() + trappedSuffix;
            if (baseLoc.toString().contains("left")) {
                path += "_left";
                trapped_path += "_left";
            } else if (baseLoc.toString().contains("right")) {
                path += "_right";
                trapped_path += "_right";
            }

            // ──────────────────────────────── Get Planks' Texture ────────────────────────────────
            try (TextureImage plankTexture = TextureImage.open(manager,
                    RPUtils.findFirstBlockTextureLocation(manager, wood.planks))
            ) {
                List<Palette> planksPalette = Palette.fromAnimatedImage(plankTexture);

                // ──────────────────────────────── Respriter Setup ────────────────────────────────
                Respriter baseRespriter;
                if (mask != null && plankTexture.getMcMeta() != null) {
                    int stripLength = Math.max(planksPalette.size(), plankTexture.getMcMeta().requiredFrameCount());
                    baseRespriter = Respriter.masked(texture, TextureOps.createSingleFrameAnimation(mask, stripLength, plankTexture.getMcMeta()));
                }
                else baseRespriter = (mask == null) ? Respriter.of(texture) : Respriter.masked(texture, mask);

                Respriter baseOverlayRespriter = Respriter.of(baseOverlay);
                List<Palette> baseOverlayPalette = Palette.fromAnimatedImage(baseOverlay);

                // ─────────────────────────── Modifying Planks' Palette ───────────────────────────

                // Remove the lava color from brimwood_planks
                if (wood.getId().toString().equals("regions_unexplored:brimwood")) {
                    planksPalette.forEach(p -> {
                        p.reduceUp();
                        p.reduceUp();
                        p.reduceUp();
                        p.reduceUp();
                    });
                }

                planksPalette.forEach(palette -> {
                    int plankSize = palette.size();
                    Palette texturePalette = Palette.fromAnimatedImage(texture, mask).getFirst();
                    int amount = texturePalette.size();

                    if (plankSize != amount) {
                        palette.matchSize(amount);
                    }

                    // brimwood_chest need to retain their darkness
                    if (!wood.getId().toString().equals("regions_unexplored:brimwood")) {
                        switch (darkControl) {
                            case 2: {
                                palette.multiplyContrast(0.5F);
                                break;
                            }
                            case 1: {
                                palette.getDarkest(1 + darkestOffset).getDarkened();
                                palette.getDarkest(2 + darkestOffset).getDarkened();
                                break;
                            }
                        }
                    }

                });

                // ────────────────────────────── Generating Textures ──────────────────────────────
                ResourceLocation normalLoc = EveryCompat.res(path);
                if (!sink.alreadyHasTextureAtLocation(manager, normalLoc)) {
                    ResourceLocation trappedLoc = EveryCompat.res(trapped_path);

                    createChestTextures(baseRespriter, baseOverlayRespriter,
                            plankTexture.getMcMeta(), planksPalette,
                            baseOverlayPalette, normalLoc,
                            trappedLoc, trappedOverlay, wood, sink);
                }

            } catch (Exception ex) {
                EveryCompat.LOGGER.error("Failed to get plank texture for Chest Block Texture: {} - {}", Utils.getID(wood.planks), ex);
            }
        } catch (Exception ex) {
            EveryCompat.LOGGER.error("Could not generate the Chest block texture: {} - {} ", wood.getId(), ex);
        }
    }

    private static void createChestTextures(Respriter baseRespriter, Respriter baseOverlayRespriter,
                                            McMetaFile planksMcMeta, List<Palette> planksPalette,
                                            List<Palette> baseOverlayPalette, ResourceLocation normalLoc,
                                            ResourceLocation trappedLoc, TextureImage trappedOverlay,
                                            WoodType wood, ResourceSink sink) {
        String woodtypeId = wood.getId().toString();

        try (TextureImage recoloredBase = (ECConfigs.NO_ANIMATED_WOODTYPES.get().stream().anyMatch(woodtypeId::matches))
                ? baseRespriter.recolor(planksPalette)
                : baseRespriter.recolorWithAnimation(planksPalette, planksMcMeta);
             TextureImage recoloredOverlay = (ECConfigs.NO_ANIMATED_WOODTYPES.get().stream().anyMatch(woodtypeId::matches))
                     ? baseOverlayRespriter.recolor(baseOverlayPalette)
                     : baseOverlayRespriter.recolorWithAnimation(baseOverlayPalette, planksMcMeta)) {

            TextureOps.applyOverlayOnExisting(recoloredBase, recoloredOverlay);

            if (trappedOverlay != null) {
                TextureImage trapped = recoloredBase.makeCopy();
                TextureOps.applyOverlay(trapped, trappedOverlay);
                sink.addTexture(trappedLoc, trapped);
            }

            if (!wood.getNamespace().equals("blue_skies") || (wood.getNamespace().equals("blue_skies") && wood.getTypeName().equals("crystallized")))
                sink.addTexture(normalLoc, recoloredBase);
        } catch (Exception e) {
            EveryCompat.LOGGER.error("Failed to create Chest block texture for: {} - {}", normalLoc, e);
        }
    }


    //      ┌──────────────────────────────────────────────────────────┐
    //      │                    MARKED FOR REMOVAL                    │
    //      └──────────────────────────────────────────────────────────┘

    /// {@link CompatChestTexture#generateChestTexture(ResourceSink, ResourceManager, String, WoodType, ResourceLocation, ResourceLocation, ResourceLocation, ResourceLocation)}
    /// <br>Simply by remove the parameter, Block
    @Deprecated(forRemoval = true)
    public static void generateChestTexture(ResourceSink handler, ResourceManager manager,
                                            String shortenedID, WoodType wood, Block block,
                                            ResourceLocation normalRLoc, ResourceLocation maskRLoc, ResourceLocation overlayRLoc,
                                            ResourceLocation trappedORLoc) {
        generateChestTexture(handler, manager, shortenedID, wood, normalRLoc, maskRLoc, overlayRLoc, trappedORLoc,
                0, 0);
    }

    /// Use {@link CompatChestTexture#generateChestTexture(ResourceSink, ResourceManager, String, WoodType, ResourceLocation, ResourceLocation, ResourceLocation, ResourceLocation)}
    /// <br>Simply by remove the parameter, Block
    @Deprecated(forRemoval = true)
    public static void generateChestTexture(ResourceSink handler, ResourceManager manager,
                                            String shortenedID, WoodType wood, Block block,
                                            ResourceLocation normalRLoc, ResourceLocation maskRLoc, ResourceLocation overlayRLoc,
                                            ResourceLocation trappedORLoc, int darkControl) {
        generateChestTexture(handler, manager, shortenedID, wood, normalRLoc, maskRLoc, overlayRLoc, trappedORLoc,
                darkControl, 0);
    }
}
