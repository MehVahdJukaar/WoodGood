package net.mehvahdjukaar.every_compat.misc;

import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ModelWarningSuppressor {

    public static int missingTexturesSize;
    public static final Set<Material> MISSING_TEXTURES = new HashSet<>();
    public static final Set<ResourceLocation> MISSING_VARIANT_BLOCKSTATES = new HashSet<>();
    public static final Set<ResourceLocation> UNLOADABLE_MODELS = new HashSet<>();

    public static void reset() {
        missingTexturesSize = 0;
        MISSING_VARIANT_BLOCKSTATES.clear();
        UNLOADABLE_MODELS.clear();
    }

    public static void report() {
        if (missingTexturesSize > 0 && !PlatHelper.isDev()) {
            String texturesFile = MISSING_TEXTURES.stream().limit(8)
                    .map(material -> "\n\t- Missing Texture : " + material.texture())
                    .collect(Collectors.joining());
            EveryCompat.LOGGER.error("Suppressed 'missing textures in model' warnings for {} of our generated models " +
                    "(they reference textures not provided by the target mod; vanilla texture is used as fallback). First few: {}",
                    missingTexturesSize, texturesFile);
        }
        if (!MISSING_VARIANT_BLOCKSTATES.isEmpty()) {
            String blockstatesFile = String.format("\n\t- %s", MISSING_VARIANT_BLOCKSTATES.stream().limit(8).toList());
            EveryCompat.LOGGER.error("{} of our blockstates have states with no model (blockstate json missing or pointing to models that were never generated). First few: {}",
                    MISSING_VARIANT_BLOCKSTATES.size(), blockstatesFile);
        }
        if (!UNLOADABLE_MODELS.isEmpty()) {
            String modelsFile = String.format("\n\t- %s", UNLOADABLE_MODELS.stream().limit(8).toList());
            EveryCompat.LOGGER.error("{} of our models could not be loaded (json missing or broken). First few: {}",
                    UNLOADABLE_MODELS.size(), modelsFile);
        }
    }
}
