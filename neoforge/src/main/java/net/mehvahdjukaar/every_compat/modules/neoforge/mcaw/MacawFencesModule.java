package net.mehvahdjukaar.every_compat.modules.neoforge.mcaw;

import com.mcwfences.kikoz.objects.DoubleGate;
import com.mcwfences.kikoz.objects.FenceHitbox;
import com.mcwfences.kikoz.objects.WiredFence;
import net.mehvahdjukaar.every_compat.modules.macaw.MacawFencesModuleAbstract;
import net.mehvahdjukaar.moonlight.api.set.leaves.LeavesType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;

//SUPPORT v1.1.1+
public class MacawFencesModule extends MacawFencesModuleAbstract {

    public MacawFencesModule(String modId) {
        super(modId);
    }

    @Override
    public ResourceLocation getTabKey() {
        return modRes("fenceitemgroup");
    }

    @Override
    public Block newFenceBlock(WoodType woodType) {
        return new FenceBlock(Utils.copyPropertySafe(woodType.planks));
    }

    @Override
    public Block newFenceGateBlock(WoodType woodType) {
        return new FenceGateBlock(woodType.toVanillaOrOak(), Utils.copyPropertySafe(woodType.planks));
    }

    @Override
    public Block newWiredFence(WoodType woodType) {
        return new WiredFence(Utils.copyPropertySafe(woodType.planks));
    }

    @Override
    public Block newDoubleGate(WoodType woodType) {
        return new DoubleGate(Utils.copyPropertySafe(getModBlock("oak_curved_gate").get())
                .sound(woodType.getSound())
                .noOcclusion()
        );
    }

    @Override
    public Block newFenceHitbox(LeavesType leavesType) {
        return new FenceHitbox(Utils.copyPropertySafe(leavesType.leaves).lightLevel((s) -> 0)
                .strength(0.2F, 0.3F).noOcclusion()
                .mapColor(leavesType.leaves.defaultMapColor()));
    }
}
