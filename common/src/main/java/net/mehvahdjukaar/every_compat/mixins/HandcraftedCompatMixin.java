package net.mehvahdjukaar.every_compat.mixins;
/*

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.mehvahdjukaar.every_compat.modules.handcrafted.HandcraftedModule;
import net.mehvahdjukaar.sleep_tight.integration.HandcraftedCompat;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Mixin(value = HandcraftedCompat.class, remap = false)
public abstract class HandcraftedCompatMixin {
    @ModifyReturnValue(method = "getAllFancyBeds", at = @At("RETURN"))
    private static Block[] addCustomFancyBeds(Block[] original) {
        List<Block> beds = new ArrayList<>(Arrays.asList(original));
        beds.addAll(HandcraftedModule.EC_FANCY_BEDS);

        return beds.toArray(Block[]::new);
    }
}
*/
