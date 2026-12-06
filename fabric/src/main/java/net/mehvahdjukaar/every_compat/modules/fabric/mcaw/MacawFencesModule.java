package net.mehvahdjukaar.every_compat.modules.fabric.mcaw;

import net.kikoz.mcwfences.objects.DoubleGate;
import net.kikoz.mcwfences.objects.FenceHitbox;
import net.kikoz.mcwfences.objects.WiredFence;
import net.mehvahdjukaar.every_compat.modules.macaw.MacawFencesModuleAbstract;
import net.mehvahdjukaar.moonlight.api.set.leaves.LeavesType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;

//See MacawFencesModuleAbstract's SUPPORTED VERSION
public class MacawFencesModule extends MacawFencesModuleAbstract {

    public MacawFencesModule(String modId) {
        super(modId);
    }

    @Override
    public Identifier getTabKey() {
        return modRes(modId);
    }

    @Override
    public Block newFenceBlock(WoodType woodType, BlockBehaviour.Properties p) {
        return new FenceBlock(p);
    }

    @Override
    public Block newFenceGateBlock(WoodType woodType, BlockBehaviour.Properties p) {
        return new FenceGateBlock(woodType.toVanillaOrOak(), p);
    }

    @Override
    public Block newWiredFence(WoodType woodType, BlockBehaviour.Properties p) {
        return new WiredFence(p);
    }

    @Override
    public Block newDoubleGate(WoodType woodType, BlockBehaviour.Properties p) {
        return new DoubleGate(p.noOcclusion());
    }

    @Override
    public Block newFenceHitbox(LeavesType leavesType, BlockBehaviour.Properties p) {
        return new FenceHitbox(p.lightLevel((s) -> 0)
                .strength(0.2F, 0.3F).noOcclusion()
                .mapColor(leavesType.leaves.defaultMapColor()));
    }

}
