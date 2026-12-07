package net.searchies.bauen.entity;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

public class SeatRenderer extends EntityRenderer<SeatEntity, EntityRenderState> {
    public SeatRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    @Override
    //? if <26.3 {
    public boolean shouldRender(SeatEntity entity, Frustum frustum, double x, double y, double z) {
    //?} else {
    /*public boolean shouldRender(SeatEntity entity, Frustum culler, double camX, double camY, double camZ, float partialTicks) {
    *///?}
        return true;
    }
}
