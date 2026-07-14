package net.actualaubrey.tf2buffmod.entity.custom.Soldier;

import com.mojang.blaze3d.vertex.PoseStack;
import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.entity.client.ModModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SoldierRenderer extends MobRenderer<SoldierEntity, SoldierModel<SoldierEntity>> {
    public SoldierRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new SoldierModel<>(pContext.bakeLayer(ModModelLayers.SOLDIER_LAYER)), 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(SoldierEntity pEntity) {
        return new ResourceLocation(Tf2buffmod.MOD_ID, "textures/entity/soldiertexture.png");
    }

    @Override
    public void render(SoldierEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {

        pPoseStack.pushPose();

        pPoseStack.scale(1.5F, 1.5F, 1.5F);

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);

        pPoseStack.popPose();
    }
}
