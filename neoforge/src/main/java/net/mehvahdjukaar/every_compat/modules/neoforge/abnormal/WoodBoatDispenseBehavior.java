package net.mehvahdjukaar.every_compat.modules.neoforge.abnormal;
/*

import net.mehvahdjukaar.moonlight.api.util.DispenserHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;

public class WoodBoatDispenseBehavior extends DispenserHelper.AdditionalDispenserBehavior {

    public interface BoatFactory {
        Boat create(Level level, double x, double y, double z);
    }

    private final BoatFactory factory;

    public WoodBoatDispenseBehavior(Item item, BoatFactory factory) {
        super(item);
        this.factory = factory;
    }

    @Override
    protected InteractionResultHolder<ItemStack> customBehavior(BlockSource source, ItemStack item) {
        Direction dir = source.state().getValue(DispenserBlock.FACING);
        ServerLevel level = source.level();
        Vec3 c = source.center();
        double d0 = 0.5625f + EntityType.BOAT.getWidth() / 2.0;
        double x = c.x() + dir.getStepX() * d0;
        double y = c.y() + dir.getStepY() * 1.125f;
        double z = c.z() + dir.getStepZ() * d0;
        BlockPos front = source.pos().relative(dir);

        Boat boat = factory.create(level, x, y, z);
        EntityType.createDefaultStackConfig(level, item, null).accept(boat);
        boat.setYRot(dir.toYRot());
        double yOff;
        if (boat.canBoatInFluid(level.getFluidState(front))) {
            yOff = 1;
        } else {
            if (!level.getBlockState(front).isAir() || !boat.canBoatInFluid(level.getFluidState(front.below()))) {
                return InteractionResultHolder.fail(item);
            }
            yOff = 0;
        }

        boat.setPos(x, y + yOff, z);
        level.addFreshEntity(boat);
        item.shrink(1);
        return InteractionResultHolder.success(item);
    }
}
*/
