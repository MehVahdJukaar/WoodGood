package net.mehvahdjukaar.every_compat.mixins.client;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.every_compat.misc.ModelWarningSuppressor;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.Map;
import java.util.function.BiConsumer;

//Prevents missing texture spam if things do fail so at least we can read the logs
@Mixin(ModelManager.class)
public class ModelManagerMixin {

    @WrapWithCondition(
            method = "loadModels",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Map;forEach(Ljava/util/function/BiConsumer;)V",
                    ordinal = 0 // Verify ordinal if loadModels has multiple Map#forEach calls
            )
    )
    private boolean everycompat$suppressMissingTextureSpam(
            Map<ModelResourceLocation, Collection<Material>> map,
            BiConsumer<ModelResourceLocation, Collection<Material>> action
    ) {
        if (!PlatHelper.isDev()) {
            map.entrySet().removeIf(entry -> {
                ModelResourceLocation model = entry.getKey();
                if (EveryCompat.isMyIdOrAddon(model.id().getNamespace())) {
                    ModelWarningSuppressor.missingTexturesSize++;
                    ModelWarningSuppressor.MISSING_TEXTURES.addAll(entry.getValue());
                    return true; // Remove from map so the original lambda never logs it
                }
                return false;
            });
        }

        // Only run the original forEach if non-EveryCompat models still have missing textures
        return !map.isEmpty();
    }

    @Inject(method = "loadModels", at = @At("TAIL"))
    private void everycompat$reportSuppressedCount(CallbackInfoReturnable<?> cir) {
        ModelWarningSuppressor.report();
        ModelWarningSuppressor.reset();
    }
}
