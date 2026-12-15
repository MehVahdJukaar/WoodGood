package net.mehvahdjukaar.every_compat.modules.neoforge.abnormal;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.boatload.client.renderer.entity.BoatloadBoatRenderer;
import com.teamabnormals.boatload.common.entity.vehicle.FurnaceBoat;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

public class WoodBoatRenderer extends BoatloadBoatRenderer {
    private final boolean furnace;

    public WoodBoatRenderer(EntityRendererProvider.Context context, boolean furnace) {
        super(context, furnace);
        this.furnace = furnace;
    }

    @Override
    public Pair<ResourceLocation, ListModel<Boat>> getModelWithLocation(Boat boat) {
        Pair<ResourceLocation, ListModel<Boat>> oak = super.getModelWithLocation(boat);
        if (boat instanceof WoodTypeBoat wb) {
            boolean lit = boat instanceof FurnaceBoat f && f.getBurnTime() > 0;
            return Pair.of(BoatLoadModule.INSTANCE.getEntityTexture(wb.getWoodType(), furnace, lit), oak.getSecond());
        }
        return oak;
    }
}
