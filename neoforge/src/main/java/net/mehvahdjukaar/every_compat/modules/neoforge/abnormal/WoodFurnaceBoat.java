package net.mehvahdjukaar.every_compat.modules.neoforge.abnormal;

import com.teamabnormals.boatload.common.entity.vehicle.FurnaceBoat;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodTypeRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class WoodFurnaceBoat extends FurnaceBoat implements WoodTypeBoat {
    private static final EntityDataAccessor<WoodType> WOOD = SynchedEntityData.defineId(WoodFurnaceBoat.class, WoodType.ENTITY_SERIALIZER.get());

    public WoodFurnaceBoat(EntityType<? extends Boat> type, Level level) {
        super(type, level);
    }

    public WoodFurnaceBoat(Level level, double x, double y, double z, WoodType wood) {
        this(BoatLoadModule.INSTANCE.furnaceBoatEntity, level);
        this.setPos(x, y, z);
        this.setDeltaMovement(Vec3.ZERO);
        this.xo = x;
        this.yo = y;
        this.zo = z;
        this.entityData.set(WOOD, wood);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(WOOD, VanillaWoodTypes.OAK);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Wood", this.entityData.get(WOOD).getId().toString());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        WoodType wood = WoodTypeRegistry.INSTANCE.get(ResourceLocation.parse(tag.getString("Wood")));
        if (wood != null) this.entityData.set(WOOD, wood);
    }

    @Override
    public WoodType getWoodType() {
        return this.entityData.get(WOOD);
    }

    @Override
    public Item getDropItem() {
        Item boat = BoatLoadModule.INSTANCE.furnaceBoats.items.get(this.getWoodType());
        return boat != null ? boat : super.getDropItem();
    }
}
