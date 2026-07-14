package net.actualaubrey.tf2buffmod.entity.custom.Engineer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.entity.client.ModModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class EngineerRenderer extends MobRenderer<EngineerEntity, EngineerModel<EngineerEntity>> {
    public EngineerRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new EngineerModel<>(pContext.bakeLayer(ModModelLayers.ENGINEER_LAYER)), 1.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(EngineerEntity pEntity) {
        return new ResourceLocation(Tf2buffmod.MOD_ID, "textures/entity/engineertexture.png");
    }

    @Override
    public void render(EngineerEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
